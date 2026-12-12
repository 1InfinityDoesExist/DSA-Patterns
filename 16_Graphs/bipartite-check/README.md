# bipartite-check

Is Graph Bipartite (LC 785). A graph is bipartite if its nodes split into two sets with every
edge crossing between them — equivalently, it can be 2-colored so no edge joins same-colored
nodes. BFS from each uncolored node, coloring each neighbor the opposite color; if you ever meet
a neighbor already wearing the *same* color, an odd-length cycle exists and the graph is not
bipartite. Looping over all starts handles disconnected graphs.

- Time: O(V+E)
- Space: O(V)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.graphs.bipartite.BipartiteCheck
```
