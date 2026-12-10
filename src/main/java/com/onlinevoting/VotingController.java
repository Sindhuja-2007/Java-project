package com.onlinevoting;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@Validated
public class VotingController {
    private final VotingService votingService;

    public VotingController(VotingService votingService) {
        this.votingService = votingService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("candidates", votingService.getCandidates());
        model.addAttribute("totalVotes", votingService.getTotalVotes());
        model.addAttribute("voteForm", new VoteForm());
        return "index";
    }

    @PostMapping("/vote")
    public String vote(@Validated @ModelAttribute("voteForm") VoteForm form,
                       RedirectAttributes redirect) {
        VotingService.VoteOutcome outcome = votingService.castVote(
                form.getVoterId(), form.getVoterName(), form.getCandidateId());
        switch (outcome) {
            case SUCCESS -> redirect.addFlashAttribute("notice", "Your vote has been recorded. Thank you for taking part.");
            case ALREADY_VOTED -> redirect.addFlashAttribute("error", "This voter ID has already been used to vote.");
            case INVALID_CANDIDATE -> redirect.addFlashAttribute("error", "That candidate is no longer available. Please choose another.");
        }
        return "redirect:/";
    }

    public static class VoteForm {
        @Min(value = 1, message = "Enter a valid voter ID.")
        private long voterId;

        @NotBlank(message = "Please enter your name.")
        @Size(max = 100, message = "Name must be 100 characters or fewer.")
        private String voterName;

        @Min(value = 1, message = "Please select a candidate.")
        private int candidateId;

        public long getVoterId() { return voterId; }
        public void setVoterId(long voterId) { this.voterId = voterId; }
        public String getVoterName() { return voterName; }
        public void setVoterName(String voterName) { this.voterName = voterName; }
        public int getCandidateId() { return candidateId; }
        public void setCandidateId(int candidateId) { this.candidateId = candidateId; }
    }
}
