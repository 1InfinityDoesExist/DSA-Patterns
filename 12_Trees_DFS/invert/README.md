# invert

Invert Tree (LC 226): mirror the tree by swapping each node's children. Post-order in spirit —
invert both subtrees, then swap. A mirror turns the inorder traversal into its reverse, which
the demo verifies.

- Time: O(n)
- Space: O(h) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treedfs.invert.InvertTree
```
