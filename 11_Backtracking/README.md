# Backtracking — Runnable Java Examples

Plain-Java algorithm demos for the Backtracking pattern. Each module is a self-contained
Maven module with a `main()` that runs the algorithm on example inputs and prints a
step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`,
Java 21, groupId `com.codivora.education`) but the modules are plain Java — no Spring
web, no server.

The core is one 8-line template: **choose -> explore -> un-choose**. Record a COPY of the
path at the leaf/node (the classic bug is storing the live list). Pruning abandons a
partial path the instant it can't lead to a valid answer, deleting whole subtrees.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `subsets` | start-index; record at every node; sort+skip for dups (LC 78/90) | O(n·2ⁿ) | O(n) |
| `permutations` | used[] over all unused; swap engine; dup skip (LC 46/47) | O(n·n!) | O(n) |
| `combination-sum` | same-index reuse + sorted break prune (LC 39/40) | O(2^t) | O(t) |
| `n-queens` | one queen per row; three sets col / r−c / r+c (LC 51) | ~O(n!) | O(n) |
| `word-search` | grid DFS, mark '#' / restore, dead-prefix prune (LC 79) | O(m·n·4ᴸ) | O(L) |
| `palindrome-partitioning` | cut choices + palindrome-prefix prune (LC 131) | O(n·2ⁿ) | O(n) |
| `generate-parentheses` | open<n and close<open invariants (LC 22) | O(Catalan(n)) | O(n) |
| `sudoku-solver` | try 1-9 per cell, row/col/box validity prune (LC 37) | exponential | O(1) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp n-queens/target/classes \
  com.codivora.education.backtracking.nqueens.NQueens
```

## PDF techniques covered

The choose -> explore -> un-choose template and the copy-at-record bug; the classic trio
(subsets via start-index, permutations via used[], combination-sum via same-index reuse +
prune); duplicate handling (sort then skip equal siblings); N-Queens' three-set diagonal
pruning; grid DFS with mark/restore (word search); palindrome-prefix pruning
(partitioning); the two invariants of generate-parentheses; and full constraint pruning in
the Sudoku solver. Complexity stated per shape: subsets O(n·2ⁿ), permutations O(n·n!).
