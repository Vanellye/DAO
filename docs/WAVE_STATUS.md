# Construction Wave Status

| Wave | Artifact | Status | Evidence |
|---|---|---|---|
| W1 Foundation hardening | v0.1 baseline | Local compile and CLI smoke passed | Main source compilation and CLI execution recorded in `SMOKE_TEST_RESULTS.md`; Gradle/JUnit not run |
| W2 Knowledge graph | `ConstructionWaves.kt` graph model | Implemented; main source compile passed | Typed edges; rejects blank endpoints, self-edges, and missing provenance |
| W3 Symbolic interpretation | `DreamscapeInterpreter` | Implemented; main source compile passed | Three plural hypothesis templates with caveats |
| W4 Creation laboratory | `CreationLab` | Implemented; main source compile passed | Review-required proposal model |
| W5 Audit and continuity | `AuditLedger` | Implemented; main source compile passed | Ordered in-memory event snapshot; not persistent storage |
| W6 Bounded orchestration | `WaveOrchestrator` | Implemented; main source compile passed | Deterministic capped local planning; external tasks deferred |
| W7 Verification expansion | Unit/regression suite + CI workflow | Implemented; execution pending CI | Negative-path tests cover provenance, unknown/mixed classes, authorization, graph integrity, dreamscape, creation, audit snapshots, and orchestration |
| W8 Adapter contracts | Local/mock contract registry | Implemented; execution pending CI | Disabled-by-default registry; allowlist, consent, governance denial, exception boundary; EXTERNAL transport blocked |

## W7 evidence requirements
Committed tests remain specifications until executed. GitHub Actions runs Gradle 8.10.2 on Java 17 for pushes to main/feature branches and pull requests targeting main. Update status only after inspecting the actual workflow run and test result.

## W8 limits
No external adapters are connected. Timeout is contract metadata only for synchronous local mocks; it is not enforced cancellation. Consent is a call-level gate, not a persistent consent ledger. External transport requires a separate security review and explicit authorization.

No gate is certified by implementation alone.
