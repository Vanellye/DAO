# DAO Construction Waves — Parallel Cadence Matrix

**Scope:** standalone DAO only. These are software-development review cadences, not physical frequencies, energy treatments, or claims about supernatural mechanisms.

## Cadence variants

| Variant | Intended use | Review depth | Work-item cap | Completion rule |
|---|---|---:|---:|---|
| PULSE | tiny bounded increments | 1 | 2 | compile or focused check recorded |
| RAPID | short implementation loops | 2 | 4 | focused tests and regression check |
| STANDARD | normal feature wave | 3 | 8 | tests, provenance, security review |
| DEEP | architecture or high-risk change | 5 | 12 | full review, negative tests, recovery plan |
| CONTINUOUS_REVIEW | repeated reassessment | 5 | 4 per cycle | no unattended execution; each cycle requires an initiated run and recorded result |

## Parallel construction lanes

1. **Foundation lane:** stable domain contracts, configuration, deterministic CLI.
2. **Knowledge lane:** graph edges, provenance, duplicate prevention, import/export consent.
3. **Reasoning lane:** evidence classification, contradictions, explicit unknowns, uncertainty.
4. **Symbolic lane:** multiple interpretations, cultural context, no diagnosis or prophecy.
5. **Creation lane:** proposals with assumptions, constraints, and human review.
6. **Verification lane:** unit, integration, negative, regression, and recovery tests.
7. **Security lane:** deny-by-default boundary, least privilege, consent, audit trail.
8. **Continuity lane:** versioned notes and reviewed learning proposals; no silent self-modification.
9. **Interoperability lane:** adapter contracts and mock tests only; integrations remain disabled until separately authorized.

## Wave sequence

- **W1 — Foundation hardening:** retain v0.1 contracts; verify clean compilation and baseline smoke tests.
- **W2 — Knowledge graph:** provenance-bearing typed edges; reject blank provenance and self-edges.
- **W3 — Symbolic interpretation:** return plural, clearly labeled hypotheses; never present them as empirical findings.
- **W4 — Creation laboratory:** generate review-required proposals with explicit assumptions.
- **W5 — Audit and continuity:** append-only in-memory event ledger; persistence requires a later explicit storage design and consent.
- **W6 — Bounded orchestration:** deterministic task planning by cadence; no network calls, background workers, or autonomous execution.
- **W7 — Verification expansion:** test invalid input, contradictory classes, unauthorized access, duplicate IDs, and interrupted workflows.
- **W8 — Adapter contracts:** local mock interfaces only; external adapters stay off by default.

## Cross-lane exit criteria

A wave is complete only when its code compiles, relevant tests run, failures are documented, and the security boundary is checked. A plan, generated artifact, or test file is not evidence that a test passed. Failed checks return to the owning lane. No wave may alter governance or another repository.

## Frequency/cadence routing

Every lane may use each cadence variant. PULSE and RAPID are for narrow low-risk work; STANDARD is the default; DEEP is mandatory for authorization, persistence, import/export, and adapter changes. CONTINUOUS_REVIEW means repeated review when explicitly invoked, not a daemon or always-on process.
