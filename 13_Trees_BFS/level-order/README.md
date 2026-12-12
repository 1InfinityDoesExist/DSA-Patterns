# level-order

Level order traversal (LC 102): the canonical BFS template. Snapshot `queue.size()` at the
start of each level and process exactly that many nodes; everything their children enqueue is,
by construction, the next level. The queue always holds `[rest of current level][next level]`.

- Time: O(n)
- Space: O(width) — the widest level, up to n/2 on a full tree

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treebfs.levelorder.LevelOrder
```
