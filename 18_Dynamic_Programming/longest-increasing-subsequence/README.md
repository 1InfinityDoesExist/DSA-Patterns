# longest-increasing-subsequence

Longest run of increasing values with gaps allowed. Two ways: the O(n^2) DP (dp[i]=1+max of smaller earlier dp), and O(n log n) patience sorting with a tails array and binary search.

- Time: O(n log n) patience / O(n^2) DP
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.lis.LongestIncreasingSubsequence
```
