# Online Voting System

A responsive voting web application built with Java 17, Spring Boot, Thymeleaf, and MySQL. The interface lets voters select from the candidate list, submit one vote per voter ID, and see the current vote count.

## Run locally

1. Install Java 17+, Maven, and MySQL.
2. Create the database: `CREATE DATABASE votingdb;`
3. Set the database connection using environment variables (defaults are `jdbc:mysql://localhost:3306/votingdb`, user `root`, and an empty password):
   - `DB_URL`
   - `DB_USERNAME`
   - `DB_PASSWORD`
4. Add candidates to the ballot, for example:
   `INSERT INTO candidates (name) VALUES ('Candidate One'), ('Candidate Two');`
5. Start the app: `mvn spring-boot:run`
6. Open [http://localhost:8080](http://localhost:8080).

On startup, `schema.sql` creates the `candidates` and `votes` tables if they do not already exist. Fresh installations have a unique constraint on `votes.voter_id`. For an existing database, confirm its columns match the schema and add a unique index only after resolving any duplicate voter IDs:

```sql
ALTER TABLE votes ADD CONSTRAINT uq_votes_voter_id UNIQUE (voter_id);
```

The legacy console Java files remain at the repository root; the Maven/Spring Boot application lives under `src/main`.

## Important security note

This is an educational prototype, not a production or government election platform. A voter ID and typed name do not authenticate a voter's identity. Before any real election, use audited identity verification, access controls, secure deployment and transport, privacy protections, independent security review, and election-specific legal/compliance review. Do not expose the demo publicly with real voter data.
