# house-robber

Rob non-adjacent houses to maximize loot. The 1-D take/skip template: dp[i]=max(dp[i-1], dp[i-2]+a[i]). Includes the walk on [2,7,9,3,1] -> 12 and shows why the naive every-other heuristic loses.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.robber.HouseRobber
```
