# level-averages

Level averages (LC 637): aggregate inside the size loop — accumulate a per-level sum, then
divide by the snapshot size. Uses a `long` accumulator so a wide level of large values cannot
overflow `int`.

- Time: O(n)
- Space: O(width)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treebfs.averages.LevelAverages
```
