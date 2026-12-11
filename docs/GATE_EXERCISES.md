# DAO Gate Doors and Exercise Requirements

A gate is **PASS** only when its exercises have been run and evidence recorded. A planned test is not a passed test.

| Gate | Exercise | Exit evidence |
|---|---|---|
| G1 Foundation | Identity, mission, repository boundary review | Approved spec and clean project boundary |
| G2 Faculties | Faculty discovery and contract validation | 17 unique faculty IDs; 7 core + 10 expanded |
| G3 Reasoning | Known, unknown, and mixed-class query exercises | No fabricated source; mixed classes remain mixed |
| G4 Library | Provenance, duplicate, and retrieval tests | Required source metadata; duplicate rejection |
| G5 Dream Weaver | Ambiguous narrative with at least three interpretations | Plural interpretations; no certainty claims |
| G6 Verification | Unsupported claim and uncertainty challenges | Unknowns surfaced; evidence labels preserved |
| G7 Interface | Blank input, normal input, and error display | Clear responses and recoverable errors |
| G8 Integration | Run without external projects or network | Standalone operation; adapters disabled |
| G9 Orchestration | Dependency ordering and failure propagation | Deterministic, bounded orchestration |
| G10 Knowledge Graph | Relationship integrity and dangling-edge test | No dangling references |
| G11 Multimodal | Text/image/audio metadata and consent tests | Inputs labeled; unsupported modalities rejected safely |
| G12 Creation Lab | Generate, classify, and review concept proposals | Ideas labeled imaginative until tested |
| G13 Null Boundary | Unauthorized read/write/governance attempts | Deny by default; audit decision |
| G14 Continuity | Export/import and deletion/consent tests | Reproducible, user-controlled records |
| G15 Interoperability | Contract tests against mock adapters | No direct cross-project writes |
| G16 Release | Full tests, docs, dependency and security review | Signed-off release evidence |

## Stress suite
- contradictory sources
- missing provenance
- prompt injection in imported content
- invalid adapter identity
- revoked consent
- interrupted processing
- duplicate records
- malformed payloads
- unknown epistemic status
- attempted governance mutation
- recovery after failed exercise

## Gate record template
For each exercise record: gate ID, test ID, software revision, environment, input fixture, expected result, actual result, PASS/FAIL/BLOCKED, reviewer, timestamp, and evidence location.
