# path-sum

Path Sum I (LC 112): does any root-to-leaf path equal the target? State flows DOWN as the
remaining target. Path Sum II (LC 113): list every such path — carry one shared path list,
add on the way down, REMOVE on the way up (backtracking), and store a COPY at each qualifying
leaf so answers aren't aliased to the mutating list.

- Time: O(n) for I, O(n^2) worst case for II (path copies)
- Space: O(h) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treedfs.pathsum.PathSum
```
