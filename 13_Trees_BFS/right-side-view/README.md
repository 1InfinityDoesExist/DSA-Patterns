# right-side-view

Right side view (LC 199): run the level-order loop but keep only the last node of each level
(`i == size - 1`) — exactly what is visible standing to the right. A left-heavy tree still has
a view: the single node on each level.

- Time: O(n)
- Space: O(width)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treebfs.rightside.RightSideView
```
