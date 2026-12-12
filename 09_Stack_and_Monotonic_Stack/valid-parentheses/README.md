# valid-parentheses

Valid parentheses (LC 20). Push every opener; on a closer, pop and check it matches the
most recent opener; the string is valid iff the stack is empty at the end. The three fail
modes are: a closer on an empty stack, a wrong top, and leftovers at the end.

- Time: O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.stack.parentheses.ValidParentheses
```
