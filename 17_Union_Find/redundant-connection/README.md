# redundant-connection

Redundant Connection (LC 684). A tree on n nodes has exactly n-1 edges; this input has one
extra, forming a single cycle. Process edges in order and union their endpoints — the first edge
whose two endpoints ALREADY share a root is the one that closes the loop, so it is the redundant
edge to remove. This is the Union-Find cycle insight applied directly.

- Time: O(E·α(n))
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.unionfind.redundant.RedundantConnection
```
