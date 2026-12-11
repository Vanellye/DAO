if(NOT DEFINED BOOK_ROOT OR NOT IS_DIRECTORY "${BOOK_ROOT}")
  message(FATAL_ERROR "BOOK_ROOT must identify books/divine-oracle")
endif()

set(required_files
  README.md
  BOOK.md
  foundations/origin-and-evidence.md
  foundations/cosmology-and-the-observable-universe.md
  foundations/consciousness-and-experience.md
  foundations/matter-energy-space-and-time.md
  foundations/emergence-and-complexity.md
  foundations/time-being-and-becoming.md
  creation/creation-philosophy.md
  creation/creative-becoming-and-practice.md
  creation/stewardship-and-the-created-world.md
  god-magic/meaning-of-magic.md
  god-magic/symbol-ritual-and-meaning.md
  ascension/ascension-as-learning.md
  ascension/discipline-of-wisdom.md
  universal-laws/laws-and-models.md
  universal-laws/what-makes-a-law.md
  appendices/glossary.md
  appendices/source-register.md
)

set(missing_files "")
foreach(relative_path IN LISTS required_files)
  if(NOT EXISTS "${BOOK_ROOT}/${relative_path}")
    list(APPEND missing_files "${relative_path}")
  endif()
endforeach()

if(missing_files)
  list(JOIN missing_files "\n  - " missing_report)
  message(FATAL_ERROR "Divine Oracle manuscript is incomplete:\n  - ${missing_report}")
endif()

message(STATUS "Divine Oracle manuscript structure is complete.")
message(STATUS "This check verifies file presence only; it does not certify factual or spiritual claims.")
