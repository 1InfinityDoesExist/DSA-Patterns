# combination-sum

Combination Sum (LC 39) with unlimited reuse: recurse with the SAME index so a number can
repeat. Sort first and BREAK (not continue) when a candidate exceeds the remaining target —
every later sibling is even bigger, so the whole tail is doomed. Combination Sum II (LC 40)
uses each number once (recurse `i+1`) and skips duplicate siblings.

- Time: O(2^target) worst case
- Space: O(target) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.backtracking.combsum.CombinationSum
```
