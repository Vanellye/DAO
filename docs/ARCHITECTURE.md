# Architecture and Data Flow

```text
User / CLI
   |
Request Classifier
   |
Context + Knowledge Library
   |
Faculty Contracts
   |
Oracle Synthesis
   |
Verification Gate
   |
Response Envelope
```

The Null Boundary surrounds adapters and external I/O. It is an authorization control, not a magical or physically impenetrable barrier. It must be tested and backed by ordinary operating-system, network, and repository permissions.

## Data record
Each record carries a stable ID, title, content, epistemic class, source, and review state. Future schema versions must add timestamps, licensing, author, and content hash.

## Failure behavior
Unknown permission, malformed input, missing provenance, and unavailable source all fail closed or return an explicit UNKNOWN state.
