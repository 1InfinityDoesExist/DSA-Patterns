# Tree BFS — Runnable Java Examples

Plain-Java algorithm demos for the Tree BFS pattern. Each module is a self-contained Maven
module with a `main()` that runs the algorithm on example inputs and prints a step-by-step
trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`) but the modules are plain Java — no Spring web, no server.

The word "level" means BFS. One queue plus one trick — the **size snapshot** — solves the
whole family. Freeze `queue.size()` at the start of a level; the queue always holds
`[rest of current level][next level so far]` and the frozen count is the divider.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `level-order` | queue + size snapshot, per-level lists (LC 102) | O(n) | O(width) |
| `right-side-view` | keep last node per level, i == size−1 (LC 199) | O(n) | O(width) |
| `level-averages` | aggregate inside the size loop, long sum (LC 637) | O(n) | O(width) |
| `zigzag` | sacred queue order, flip output via deque (LC 103) | O(n) | O(width) |
| `min-depth` | first leaf polled = answer, early exit (LC 111) | O(n) | O(width) |
| `connect-next-right` | dummy+tail chain, O(1) extra space (LC 117) | O(n) | O(1) |
| `bottom-up-levels` | standard BFS then flip the levels (LC 107) | O(n) | O(width) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp zigzag/target/classes \
  com.codivora.education.treebfs.zigzag.ZigzagLevelOrder
```

## PDF techniques covered

The level-order template with the size-snapshot invariant; the variant tweaks that reuse the
same loop (right-side view = last node, level averages = sum-then-divide with a long
accumulator, zigzag = flip the output list not the queue); min-depth exploiting BFS's early
exit and the one-child-is-not-a-leaf trap; connect-next-right in O(1) extra space using the
already-linked level plus a dummy head and tail (LC 117, general trees); and bottom-up levels
by inserting at the front or collecting top-down and reversing once. The queue-holds-two-
segments invariant and the BFS-width vs DFS-height memory trade-off are shown throughout.
