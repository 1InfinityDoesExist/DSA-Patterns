# inorder-successor

Inorder successor and predecessor (LC 285) in O(h) without a traversal. Successor of x = the
deepest ancestor still greater than x (remembered on each left turn); predecessor = the deepest
ancestor still smaller than x (remembered on each right turn). Returns null past the ends.

- Time: O(h)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bst.successor.InorderSuccessor
```
