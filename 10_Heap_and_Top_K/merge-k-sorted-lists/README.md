# merge-k-sorted-lists

Merge K sorted linked lists (LC 23). The next output node is always the smallest among the
K current heads — a rolling minimum over K candidates — so keep a min-heap of the K head
nodes: poll the winner, append it, and push its successor. N total nodes, log k per op, so
O(N log k) with O(k) space.

- Time: O(N log k)
- Space: O(k)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.heap.mergek.MergeKSortedLists
```
