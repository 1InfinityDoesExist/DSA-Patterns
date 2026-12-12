# partition-equal-subset

Subset-sum framed as 0/1 knapsack: can the array split into two equal-sum halves? Reachable-sum boolean DP with the backward capacity loop so each number is used once. Odd totals short-circuit to false.

- Time: O(n * sum)
- Space: O(sum)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.partition.PartitionEqualSubset
```
