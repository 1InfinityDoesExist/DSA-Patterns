# cycle-detection

Floyd's tortoise and hare (LC 141). Slow moves one node, fast moves two; inside a cycle the gap shrinks by exactly one per tick, so they must meet. Guard `fast != null && fast.next != null` to avoid NPEs; compare node references, not values.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.fastslow.detection.CycleDetection
```
