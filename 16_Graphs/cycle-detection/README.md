# cycle-detection

Detecting a cycle depends on the graph type. In an **undirected** graph every edge walks both
ways, so the edge you just arrived on always looks like a back edge — ignore that one immediate
parent, and any *other* already-visited neighbor is a real cycle. In a **directed** graph use
three colors: WHITE (untouched), GRAY (discovered, still on the recursion stack), BLACK
(finished). Following an edge into a GRAY node is a back edge into something still open — a
cycle. Both run in O(V+E).

- Time: O(V+E)
- Space: O(V)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.graphs.cycle.CycleDetection
```
