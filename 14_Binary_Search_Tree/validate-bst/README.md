# validate-bst

Validate BST (LC 98) two correct ways: an inherited `(low, high)` window (left turn tightens
`high`, right turn tightens `low`, using `long` bounds for MIN/MAX edge values), and a
strictly-increasing inorder walk with one `prev` pointer. Includes the 10/5/12 counterexample
that defeats the naive parent-child check.

- Time: O(n)
- Space: O(h) recursion

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bst.validate.ValidateBst
```
