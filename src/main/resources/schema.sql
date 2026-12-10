CREATE TABLE IF NOT EXISTS candidates (
    id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(150) NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS votes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    voter_id BIGINT NOT NULL,
    voter_name VARCHAR(100) NOT NULL,
    candidate_id INT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uq_votes_voter_id UNIQUE (voter_id),
    CONSTRAINT fk_votes_candidate FOREIGN KEY (candidate_id) REFERENCES candidates (id)
) ENGINE=InnoDB;
