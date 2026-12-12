# bst-from-sorted-array

Convert a sorted array to a height-balanced BST (LC 108): the middle element is the root,
recurse on the left half and the right half. This is binary search run backwards — balance is
guaranteed by construction, and the inorder of the result recovers the original array.

- Time: O(n)
- Space: O(log n) recursion

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bst.fromsorted.BstFromSortedArray
```
