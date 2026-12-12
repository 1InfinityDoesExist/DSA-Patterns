# connected-components

Counting connected components in an undirected graph. A single DFS only reaches one component,
so you loop over every vertex and launch a fresh DFS from each still-unvisited one — each launch
is one new component. This is the same explore-and-mark energy as Number of Islands, and it is
why you must always loop all starts: a disconnected graph would otherwise miss whole regions.

- Time: O(V+E)
- Space: O(V)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.graphs.components.ConnectedComponents
```
