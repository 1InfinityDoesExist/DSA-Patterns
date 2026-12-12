# min-stack

Min-stack (LC 155) with O(1) `push`, `pop`, `top`, and `getMin`. A second stack records
the minimum-so-far at each depth, so every entry answers "what was the minimum when the
stack was this tall?" Pops rewind both stacks together, restoring history for free.

- Time: O(1) per operation
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.stack.minstack.MinStack
```
