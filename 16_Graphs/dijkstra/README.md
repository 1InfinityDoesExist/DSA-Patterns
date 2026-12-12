# dijkstra

Weighted single-source shortest paths (LC 743 Network Delay Time in spirit). Dijkstra is BFS
upgraded with a min-heap: keep `dist[]` (best cost so far, all infinity except the source) and
`parent[]` (to trace the path back). Always pop the closest unsettled node — the moment you pop
it, its distance is final because every remaining edge only adds non-negative weight — then
relax its edges: if going through this node is cheaper for a neighbor, update and re-queue. Uses
lazy deletion (skip stale heap entries). Non-negative weights only; negatives need Bellman-Ford.

- Time: O((V+E) log V)
- Space: O(V)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.graphs.dijkstra.Dijkstra
```
