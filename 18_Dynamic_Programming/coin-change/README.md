# coin-change

Fewest coins for a target, a knapsack cousin: dp[amt]=1+min over coins dp[amt-coin]. Carries the famous greedy counterexample — coins {1,3,4}, amount 6: greedy 4+1+1=3 coins is WRONG, DP gives 3+3=2.

- Time: O(amount * coins)
- Space: O(amount)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.coins.CoinChange
```
