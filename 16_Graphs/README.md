# Graphs — Runnable Java Examples

Plain-Java algorithm demos for the Graphs pattern. Each module is a self-contained Maven
module with a `main()` that runs the algorithm on example inputs and prints a step-by-step
trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`) but the modules are plain Java — no Spring web, no server.

A graph is nodes plus edges, stored as an adjacency list (a map from node to neighbors,
O(V+E), the sparse-friendly default). Grids are graphs in disguise: a cell is a node and its
four directions are edges. The one non-negotiable habit is the visited set marked at the right
moment (on enqueue, not dequeue) — graphs have cycles, and without it a traversal loops
forever. Four tools cover most of it: DFS explores and marks, BFS gives shortest unweighted
paths, topological sort orders a DAG (and detects cycles for free), and Dijkstra handles
weighted shortest paths with a min-heap.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `bfs-dfs` | adjacency-list BFS (rings) + DFS (recursive & iterative) | O(V+E) | O(V) |
| `connected-components` | count components via DFS over all starts | O(V+E) | O(V) |
| `topological-sort` | Kahn's in-degree queue + DFS reverse post-order | O(V+E) | O(V) |
| `dijkstra` | min-heap, dist[]+parent[], relax, path reconstruct (LC 743) | O((V+E) log V) | O(V) |
| `zero-one-bfs` | deque: 0-edge to front, 1-edge to back | O(V+E) | O(V) |
| `cycle-detection` | undirected visited-parent + directed 3-color | O(V+E) | O(V) |
| `number-of-islands` | grid flood-fill DFS, in-place sink (LC 200) | O(rows·cols) | O(rows·cols) |
| `course-schedule` | Kahn's topo sort, processed<V ⇒ cycle (LC 207) | O(V+E) | O(V) |
| `word-ladder` | shortest transformation as BFS on a word graph (LC 127) | O(N·L·26) | O(N·L) |
| `bipartite-check` | 2-coloring via BFS, conflict ⇒ odd cycle (LC 785) | O(V+E) | O(V) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp dijkstra/target/classes com.codivora.education.graphs.dijkstra.Dijkstra
```

## PDF techniques covered

The adjacency-list representation and the visited-set discipline (mark on enqueue, the classic
diamond-graph bug); BFS exploring in distance rings so first touch is a shortest path; DFS as
explore-and-mark (recursive and iterative stack) for connectivity; connected components by
looping over all starts so disconnected graphs are handled; topological sort both ways (Kahn's
peel-the-in-degree-0 queue and DFS reverse post-order) with cycle detection free of charge;
Dijkstra as BFS upgraded with a min-heap (pop-min is final, relax neighbors, non-negative
weights only) with path reconstruction; 0-1 BFS via a deque; directed vs undirected cycle
detection (3-color WHITE/GRAY/BLACK back-edge vs visited-but-not-parent); grid-as-graph flood
fill for Number of Islands; course schedule as topo sort; word ladder as BFS on an implicit
word graph; and bipartite checking by 2-coloring where a same-color conflict proves an odd
cycle.
