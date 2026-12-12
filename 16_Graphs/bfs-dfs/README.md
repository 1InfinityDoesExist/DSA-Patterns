# bfs-dfs

Adjacency-list traversal, the two skeletons every graph algorithm builds on. BFS uses a queue
and marks each node visited on enqueue (not dequeue — the classic diamond-graph bug lets a node
enter the queue twice), so nodes come out in nondecreasing distance order and first touch is a
shortest path. DFS is the same skeleton with a stack or recursion: it dives down one branch
before trying others, so it finds *a* path and full components but not shortest paths. Both
carry a visited set because graphs have cycles.

- Time: O(V+E)
- Space: O(V)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.graphs.traversal.GraphTraversal
```
