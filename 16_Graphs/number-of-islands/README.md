# number-of-islands

Grids are graphs (LC 200): a cell is a node and its four directions are edges. Scan row-major,
and every time you find an unvisited land cell it is a new island — increment, then flood-fill
DFS from it, sinking the entire connected landmass so it is never counted again. Mutating the
grid in place ('1' → '0') serves as the visited set, so no extra array is needed. The number of
flood-fill launches equals the number of islands.

- Time: O(rows·cols)
- Space: O(rows·cols) worst-case recursion

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.graphs.islands.NumberOfIslands
```
