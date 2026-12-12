# dsu-basic

The Disjoint Set Union from scratch, with both optimizations. `find(x)` climbs `parent[]` to the
root and applies **path compression** — re-pointing every node on the path straight at the root
so future finds are O(1). `union(a, b)` links the two roots using **union by rank** (hang the
shorter tree under the taller). A parallel `size[]` shows union by size, and a `count` tracks the
number of disjoint sets. Together these give near-O(α(n)) amortized per operation, where α is the
inverse-Ackermann function (≤ 4 for any realistic input).

- Time: ~O(α(n)) amortized per find/union
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.unionfind.dsu.DisjointSet
```
