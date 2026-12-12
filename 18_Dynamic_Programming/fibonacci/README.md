# fibonacci

The canonical climb done four ways: naive recursion (exponential from repeated subtrees), top-down memoization (each of n states computed once), bottom-up tabulation, and the two-variable rolling form. Same recurrence f(n)=f(n-1)+f(n-2), four implementations, one payoff: O(2^n) collapses to O(n).

- Time: O(n)
- Space: O(1) space-optimized

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.fib.Fibonacci
```
