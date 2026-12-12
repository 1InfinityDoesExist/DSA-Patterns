# zigzag

Zigzag level order (LC 103): the queue enqueue order stays sacred (always left child then
right child); a per-level flag decides whether the level list is built with `addLast`
(left-to-right) or `addFirst` (right-to-left) via a deque. Flip the output, never the queue.

- Time: O(n)
- Space: O(width)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treebfs.zigzag.ZigzagLevelOrder
```
