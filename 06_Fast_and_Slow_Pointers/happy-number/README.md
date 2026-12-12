# happy-number

LC 202. The digit-square-sum sequence is a hidden linked list (tail + cycle). Run Floyd on the VALUES: if slow and fast meet at 1 the number is happy, otherwise they meet inside a loop.

- Time: O(log n) per step, bounded steps
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.fastslow.happy.HappyNumber
```
