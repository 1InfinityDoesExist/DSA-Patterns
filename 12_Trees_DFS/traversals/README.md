# traversals

Pre-, in-, and post-order traversal in three forms: recursive, iterative with an explicit
stack (needed on deep skewed trees where recursion would overflow), and Morris inorder which
threads each node to its inorder predecessor for O(1) extra space. Preorder = copy/serialize,
inorder on a BST = sorted, postorder = combine children's answers.

- Time: O(n)
- Space: O(h) recursive/iterative, O(1) Morris

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treedfs.traversals.Traversals
```
