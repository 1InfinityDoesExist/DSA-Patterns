# exchange-argument

Two halves of greedy judgment. Part 1 runs interval-scheduling greedy against brute-force optimal on 20000 random cases and finds zero mismatches (empirical backing for the exchange argument). Part 2 is the where-greedy-fails contrast: 0/1 knapsack by ratio gives 160 while the optimum is 220, so it is a DP problem.

- Time: scheduling O(n log n) / brute force O(2^n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.greedy.proof.ExchangeArgument
```
