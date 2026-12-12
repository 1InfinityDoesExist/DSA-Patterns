# validate-bst

Validate BST (LC 98) via an inherited `(low, high)` window rather than fragile parent-child
comparisons: a left child tightens `high` to `node.val`, a right child tightens `low`. Uses
`long` bounds so `Integer.MIN_VALUE`/`MAX_VALUE` node values are handled. Equal values are
rejected (strict inequality).

- Time: O(n)
- Space: O(h) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treedfs.validatebst.ValidateBst
```
