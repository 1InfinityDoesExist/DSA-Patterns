# climbing-stairs

Count the ways to the top taking 1 or 2 steps. STATE dp[i]=ways to reach step i; the last move was 1 or 2 steps, so dp[i]=dp[i-1]+dp[i-2] — Fibonacci in a costume. Shows memo, table, and the two-variable space trick.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.stairs.ClimbingStairs
```
