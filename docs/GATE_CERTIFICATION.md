# DAO Gate Certification Matrix

This matrix defines the evidence required before any gate can be marked certified. A source file, passing smoke test, or implementation claim is not certification by itself.

## Gate order

| Gate | Domain | Required evidence | Current status |
|---|---|---|---|
| G9 | CI failure diagnosis | Inspect the exact failed job steps/logs or reproduce the failure in a controlled Java 17 / Gradle 8.10.2 environment; record the cause and corrective change | BLOCKED: GitHub run #10 job logs and steps are unavailable through the connected API |
| G10 | Reproducible verification | Run the complete Gradle/JUnit suite against the recorded branch HEAD; retain test counts, failures, environment, and commit SHA; repeat after any correction | NOT CERTIFIED: full suite has not been observed passing |
| G11 | Epistemic integrity and provenance | Tests prove source/provenance requirements, UNKNOWN handling, mixed-class separation, and no conversion of symbolic/philosophical content into empirical proof | PARTIAL: current tests cover key cases; full suite awaits G10 |
| G12 | Authorization and Null Boundary | Negative tests for unknown identities, governance mutation, unconsented writes, and unauthorized capability access; default-deny behavior demonstrated | PARTIAL: current tests cover governance and unconsented library writes |
| G13 | Adapter isolation and consent | Prove disabled-by-default behavior, operation allowlists, operation-specific consent, bounded failures, external-transport denial, and revocation; verify no ambient credentials/filesystem/network access | PARTIAL: local/mock contract tests exist; no external adapter is connected |
| G14 | Audit and learning continuity | Demonstrate append-only event integrity, provenance, actor/action/outcome attribution, durable storage, review, and reversible/versioned learning proposals | NOT CERTIFIED: current audit ledger is in-memory only; durable persistence and tamper evidence are absent |
| G15 | Bounded orchestration | Demonstrate deterministic cadence caps, duplicate-ID rejection, external-task deferral, no background execution, and no autonomous mutation | PARTIAL: local planning and cap smoke tests exist; complete suite awaits G10 |
| G16 | Release and integration readiness | All prior gates certified; threat model and adapter review complete; documentation and versioning consistent; explicit human approval for merge/release | NOT CERTIFIED: dependent gates remain open |

## Certification rules

1. Gates are sequential. G10 cannot be certified while G9's failure remains unexplained.
2. A gate is certified only when its evidence is reproducible at a named commit SHA.
3. A failed, missing, or inaccessible test result is not a pass.
4. Symbolic, imaginative, philosophical, and empirical claims remain explicitly distinguished.
5. External adapters remain disabled. No secrets, broad network access, or ambient host capabilities are introduced.
6. No persistent learning write, governance change, merge, tag, release, or publication is authorized by this matrix.
7. Corrections must be made on `feature/dao-v0.2-foundation`; preserve `main` and the existing draft PR.

## Current blocker

The latest observed workflow run is #10 (ID `48870635080`). Its `test` job (ID `150285837861`) concluded `failure`, but the available connector returned no step summaries and job-log retrieval returned `NOT_FOUND / BlobNotFound`. The cause is unknown. Do not apply speculative build changes or mark verification successful.
