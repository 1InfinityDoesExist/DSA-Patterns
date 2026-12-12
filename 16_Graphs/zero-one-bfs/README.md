# zero-one-bfs

The bridge between BFS and Dijkstra. When every edge weight is 0 or 1, you do not need a heap:
use a double-ended queue. Relax a 0-weight edge by pushing the neighbor to the FRONT (same
distance, process it now), and a 1-weight edge by pushing to the BACK (one further out). The
deque stays sorted by distance automatically, so you get Dijkstra's answer in O(V+E) instead of
O((V+E) log V).

- Time: O(V+E)
- Space: O(V)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.graphs.zeroonebfs.ZeroOneBfs
```
