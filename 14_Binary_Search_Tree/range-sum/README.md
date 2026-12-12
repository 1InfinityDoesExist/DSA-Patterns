# range-sum

Range Sum of BST (LC 938): sum the keys in `[low, high]`, using the property to prune. When
`node.val < low` the whole left subtree is below the window (recurse right only); when
`node.val > high` the whole right subtree is above it (recurse left only); otherwise count the
node and recurse both sides.

- Time: O(h + count in range)
- Space: O(h) recursion

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bst.rangesum.RangeSum
```
