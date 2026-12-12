# min-depth

Minimum depth (LC 111): BFS returns on the FIRST leaf it polls — that leaf is provably the
shallowest, so BFS exits early where DFS would have to finish the whole tree. Handles the
anti-trap that a node with one child is not a leaf.

- Time: O(n) worst case, far less with early exit
- Space: O(width)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treebfs.mindepth.MinDepth
```
