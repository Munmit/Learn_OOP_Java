# User stories

## US-01: Create an individual client
**As** an onboarding officer **I want** to register an individual client **so that** they can be served.

**Acceptance criteria**
- Given a valid name, email and adult date of birth, when I POST /clients, then I get 201 and the new client's id
- Given a malformed email, when I POST /clients, then I get 400 with a clear error message
- Given an email that already exists, when I POST /clients, then I get 409

## US-02 ... US-06
Write these yourself. Suggested: corporate client creation, fetch by id (404 case), migration run, rejects report, duplicate handling.
