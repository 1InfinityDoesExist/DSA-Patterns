# longest-common-subsequence

Two strings laid against each other as a 2-D grid: match steps diagonally (1+diag), mismatch takes max(up,left). Recovers an actual subsequence by back-tracing and shows the two-row space optimization.

- Time: O(m * n)
- Space: O(n) two rows

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.lcs.LongestCommonSubsequence
```
