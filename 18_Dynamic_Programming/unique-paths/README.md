# unique-paths

Robot moving only right or down: dp[r][c]=dp[r-1][c]+dp[r][c-1]. Shows the grid fill, the one-row space optimization, and the obstacle variant (Unique Paths II) that zeroes blocked cells.

- Time: O(rows * cols)
- Space: O(cols) one row

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.paths.UniquePaths
```
