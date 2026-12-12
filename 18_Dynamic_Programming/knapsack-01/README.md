# knapsack-01

dp[i][cap]=best value using the first i items at capacity cap, deciding TAKE or SKIP per item. Walks the 2-D table, back-traces the chosen items, and demonstrates the 1-D direction rule: capacity loop BACKWARD = each item once (0/1), FORWARD = unbounded.

- Time: O(n * W) pseudo-polynomial
- Space: O(W) rolling

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.knapsack.Knapsack01
```
