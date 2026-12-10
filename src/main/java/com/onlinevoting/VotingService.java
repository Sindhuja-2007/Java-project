package com.onlinevoting;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VotingService {
    private final JdbcTemplate jdbc;

    public VotingService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CandidateResult> getCandidates() {
        return jdbc.query("""
                SELECT c.id, c.name, COUNT(v.candidate_id) AS vote_count
                FROM candidates c
                LEFT JOIN votes v ON v.candidate_id = c.id
                GROUP BY c.id, c.name
                ORDER BY c.id
                """, (rs, rowNum) -> new CandidateResult(
                rs.getInt("id"), rs.getString("name"), rs.getLong("vote_count")));
    }

    public long getTotalVotes() {
        Long total = jdbc.queryForObject("SELECT COUNT(*) FROM votes", Long.class);
        return total == null ? 0 : total;
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public VoteOutcome castVote(long voterId, String voterName, int candidateId) {
        if (Boolean.TRUE.equals(jdbc.queryForObject(
                "SELECT EXISTS(SELECT 1 FROM votes WHERE voter_id = ?)", Boolean.class, voterId))) {
            return VoteOutcome.ALREADY_VOTED;
        }
        Integer candidateExists = jdbc.queryForObject(
                "SELECT COUNT(*) FROM candidates WHERE id = ?", Integer.class, candidateId);
        if (candidateExists == null || candidateExists == 0) return VoteOutcome.INVALID_CANDIDATE;

        try {
            jdbc.update("INSERT INTO votes (voter_id, voter_name, candidate_id) VALUES (?, ?, ?)",
                    voterId, voterName.trim(), candidateId);
            return VoteOutcome.SUCCESS;
        } catch (DuplicateKeyException duplicate) {
            // The unique voter_id constraint is the final guard against concurrent duplicate submissions.
            return VoteOutcome.ALREADY_VOTED;
        }
    }

    public enum VoteOutcome { SUCCESS, ALREADY_VOTED, INVALID_CANDIDATE }
}
