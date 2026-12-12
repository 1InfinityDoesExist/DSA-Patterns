# fractional-knapsack

When items are divisible, ratio-greedy is provably optimal: fill by descending value/weight and slice the last item to fit. Shown on A(60,10) B(100,20) C(120,30), capacity 50 -> 240, contrasted with the same items under 0/1 rules where greedy loses. The constraint, not intuition, decides.

- Time: O(n log n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.greedy.knapsack.FractionalKnapsack
```
