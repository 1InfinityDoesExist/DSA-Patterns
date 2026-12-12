# cycle-length

After phase 1 the meeting node is guaranteed inside the loop. Park one pointer there and jog the other around once, counting hops back to it; that count is the loop size.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.fastslow.length.CycleLength
```
