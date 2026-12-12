# generate-parentheses

Generate Parentheses (LC 22): build all balanced strings of n pairs. Two invariants do all
the pruning — add `'('` only while `open < n`, and add `')'` only while `close < open`. Any
string that reaches length 2n is therefore guaranteed balanced. The count follows the
Catalan numbers.

- Time: O(Catalan(n)) = O(4ⁿ / n^1.5)
- Space: O(n) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.backtracking.parentheses.GenerateParentheses
```
