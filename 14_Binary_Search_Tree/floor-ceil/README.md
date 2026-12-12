# floor-ceil

Floor and ceil in a BST via a closest-candidate walk (O(h)). floor(x) = largest key <= x: on a
smaller node, remember it and go right. ceil(x) = smallest key >= x: on a larger node, remember
it and go left. Returns null when no such key exists.

- Time: O(h)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bst.floorceil.FloorCeil
```
