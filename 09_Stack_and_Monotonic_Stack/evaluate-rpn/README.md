# evaluate-rpn

Evaluate Reverse Polish (postfix) Notation (LC 150). Operands push; an operator pops the
two most recent operands, applies itself, and pushes the result. Postfix already encodes
evaluation order, so there is no precedence logic at all.

- Time: O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.stack.rpn.EvaluateRpn
```
