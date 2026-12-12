# detect-cycle-undirected

Cycle detection in an undirected graph, the Union-Find way (contrast with the DFS visited-parent
method in the Graphs folder). Process edges one by one and union their endpoints — if an edge's
two endpoints already share a root, that edge closes a loop and the graph has a cycle. This is
the same core idea as Redundant Connection, and it answers cycle questions as edges stream in
without needing the full adjacency structure.

- Time: O(E·α(V))
- Space: O(V)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.unionfind.cycle.DetectCycle
```
