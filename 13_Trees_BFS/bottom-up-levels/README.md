# bottom-up-levels

Bottom-up level order (LC 107): run the standard BFS, then flip the level order. Two ways are
shown — insert each finished level at the front of the result, or collect top-down and reverse
once (O(1) appends plus a single reverse, which avoids repeated front-insertion shifts).

- Time: O(n)
- Space: O(width)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treebfs.bottomup.BottomUpLevels
```
