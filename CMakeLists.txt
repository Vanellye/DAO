cmake_minimum_required(VERSION 3.20)

project(DivineOracleBooks VERSION 0.1.0 LANGUAGES NONE)

# Markdown is the editable source of truth. CMake supplies safe authoring,
# preparation, and completeness-check targets without changing DAO's Gradle build.
set(DAO_BOOK_SOURCE_DIR "${CMAKE_CURRENT_SOURCE_DIR}/books/divine-oracle")
set(DAO_BOOK_OUTPUT_DIR "${CMAKE_CURRENT_BINARY_DIR}/divine-oracle-book")

set(DAO_BOOK_SECTION "foundations" CACHE STRING "Section for a new Divine Oracle chapter")
set_property(CACHE DAO_BOOK_SECTION PROPERTY STRINGS
  foundations creation god-magic ascension universal-laws appendices)
set(DAO_BOOK_TITLE "Untitled Chapter" CACHE STRING "Title for a new Divine Oracle chapter")
set(DAO_BOOK_SLUG "new-chapter" CACHE STRING "Lowercase filename slug for a new chapter")

add_custom_target(divine_oracle_book_sources
  COMMENT "Divine Oracle Markdown sources are in books/divine-oracle")

add_custom_target(prepare_divine_oracle_book
  COMMAND "${CMAKE_COMMAND}" -E rm -rf "${DAO_BOOK_OUTPUT_DIR}"
  COMMAND "${CMAKE_COMMAND}" -E make_directory "${DAO_BOOK_OUTPUT_DIR}"
  COMMAND "${CMAKE_COMMAND}" -E copy_directory
          "${DAO_BOOK_SOURCE_DIR}" "${DAO_BOOK_OUTPUT_DIR}"
  COMMENT "Copying editable Divine Oracle manuscript sources into the build workspace"
  VERBATIM)

add_custom_target(validate_divine_oracle_book
  COMMAND "${CMAKE_COMMAND}" "-DBOOK_ROOT=${DAO_BOOK_SOURCE_DIR}"
          -P "${CMAKE_CURRENT_SOURCE_DIR}/cmake/ValidateDivineOracleBook.cmake"
  COMMENT "Checking required Divine Oracle manuscript chapters"
  VERBATIM)

add_custom_target(new_divine_oracle_chapter
  COMMAND "${CMAKE_COMMAND}"
          "-DBOOK_ROOT=${DAO_BOOK_SOURCE_DIR}"
          "-DSECTION=${DAO_BOOK_SECTION}"
          "-DTITLE=${DAO_BOOK_TITLE}"
          "-DSLUG=${DAO_BOOK_SLUG}"
          -P "${CMAKE_CURRENT_SOURCE_DIR}/cmake/NewDivineOracleChapter.cmake"
  COMMENT "Creating a new Markdown chapter without overwriting existing work"
  VERBATIM)

message(STATUS "Divine Oracle manuscript source: ${DAO_BOOK_SOURCE_DIR}")
message(STATUS "Prepared manuscript workspace: ${DAO_BOOK_OUTPUT_DIR}")
message(STATUS "DAO's Gradle/Kotlin build remains independent of this CMake authoring layer.")
