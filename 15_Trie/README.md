# Trie — Runnable Java Examples

Plain-Java algorithm demos for the Trie (prefix tree) pattern. Each module is a self-contained
Maven module with a `main()` that runs the algorithm on example inputs and prints a
step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`) but the modules are plain Java — no Spring web, no server.

The path IS the word. Words share their common prefixes as paths, so insert/search/startsWith
each cost O(word length), independent of dictionary size. A node stores no character (the
letter lives on the edge) plus one `isEndOfWord` flag that separates a real word from a mere
prefix — forgetting it (search("ca") returning true because "cat" exists) is the classic bug.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `trie-basic` | 26-array node, insert/search/startsWith + delete (LC 208) | O(L) per op | O(total chars · 26) |
| `word-dictionary` | '.' wildcard = trie + backtracking DFS (LC 211) | O(L) / O(26^dots·…) | O(L) |
| `replace-words` | walk, stop at first isEndOfWord (LC 648) | O(total chars) | O(roots) |
| `autocomplete` | walk to prefix node, DFS subtree, sorted (LC 208 follow-up) | O(L + matches) | O(L) |
| `longest-word` | descend only into word-end children, tie-break (LC 720) | O(total chars) | O(L) |
| `word-search-ii` | trie prunes grid DFS in lockstep (LC 212) | O(cells · 4^L) pruned | O(total chars) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp word-search-ii/target/classes \
  com.codivora.education.trie.wordsearch.WordSearchII
```

## PDF techniques covered

The from-scratch node (26-slot children array + isEndOfWord) with the letter-on-the-edge
insight; insert/search/startsWith as one O(L) walk each and the single-line search-vs-startsWith
difference; bottom-up delete that unmarks then prunes only childless non-word nodes so shared
prefixes survive; the '.' wildcard branching into all children (trie + backtracking); replace-
words stopping at the first isEndOfWord; autocomplete as walk-to-prefix then subtree DFS (the
completion list is the subtree); longest-word buildable one letter at a time with lexicographic
tie-breaking; and the Word Search II combo where a single trie acts as a shared-prefix pruning
oracle over the grid DFS (word stored on the end node and nulled after a hit for dedup, cell
marked '#' and restored — choose/explore/un-choose).
