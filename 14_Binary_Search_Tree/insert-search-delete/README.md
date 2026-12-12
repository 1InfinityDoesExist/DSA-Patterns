# insert-search-delete

Core BST operations, each a single root-to-leaf walk (O(h)). Insert falls to an empty leaf.
Search compares and steps. Delete handles the three cases: leaf (unlink), one child (splice),
and two children — overwrite with the inorder successor (leftmost of the right subtree) and
delete that successor, which is now an easy leaf/one-child case.

- Time: O(h) per op — log n balanced, n degenerate
- Space: O(h) recursion

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bst.isd.BstOperations
```
