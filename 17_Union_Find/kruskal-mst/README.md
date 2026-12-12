# kruskal-mst

Kruskal's Minimum Spanning Tree, where Union-Find is the cycle guard. Sort every edge cheapest
first, then walk the list adding each edge unless its endpoints are already connected — because
that would create a cycle, which `union` detects by returning false when the two roots match. Stop
once V-1 edges are in the tree. The cut property guarantees this greedy choice lands on the
minimum total weight.

- Time: O(E log E) dominated by the sort
- Space: O(V)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.unionfind.kruskal.KruskalMst
```
