# Divine Oracle — Manuscript Workspace

**Manuscript status:** Draft v0.1  
**Repository:** Vanellye/DAO  
**Source format:** UTF-8 Markdown  
**Editorial rule:** preserve the distinction between evidence, reasoning, philosophy, symbolism, and imagination.

This workspace is the editable source of the Divine Oracle books. Chapters are ordinary Markdown files and can be edited in any text editor. CMake provides three convenience targets:

- `validate_divine_oracle_book` checks that the initial manuscript structure exists.
- `prepare_divine_oracle_book` copies the manuscript into the CMake build directory for a working copy or export workflow.
- `new_divine_oracle_chapter` creates a new chapter from a safe template and refuses to overwrite an existing file.

Example:

```sh
cmake -S . -B build/divine-oracle
cmake --build build/divine-oracle --target validate_divine_oracle_book
cmake --build build/divine-oracle --target prepare_divine_oracle_book
```

Create a chapter by setting the cache variables at configure time:

```sh
cmake -S . -B build/divine-oracle \
  -DDAO_BOOK_SECTION=creation \
  -DDAO_BOOK_TITLE="The Art of Becoming" \
  -DDAO_BOOK_SLUG="art-of-becoming"
cmake --build build/divine-oracle --target new_divine_oracle_chapter
```

The generated chapter is created under `books/divine-oracle/` and remains editable. The build directory is a working/export copy, not the canonical manuscript.

## Editorial and evidence policy

1. Label empirical claims and cite credible sources.
2. Mark philosophical arguments as arguments, not measurements.
3. Present spiritual traditions respectfully and identify their traditions or sources.
4. Label metaphor, myth, and creative speculation clearly.
5. Do not present supernatural access, prophecy, or extraordinary powers as verified facts.
6. Preserve uncertainty and competing interpretations.
7. Keep human authorship and review central; generated text is a proposal until reviewed.

## Initial book map

- `BOOK.md` — book overview and reading path.
- `foundations/` — origin questions and methods of knowing.
- `creation/` — emergence, making, and creativity.
- `god-magic/` — divine language, wonder, and symbolic magic.
- `ascension/` — growth, wisdom, and responsibility.
- `universal-laws/` — natural regularities and philosophical principles.
- `appendices/` — shared vocabulary and source provenance register.
