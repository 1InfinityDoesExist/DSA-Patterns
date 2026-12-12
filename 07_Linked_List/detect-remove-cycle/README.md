# detect-remove-cycle

Floyd detects the cycle and locates its start (LC 142), then walk to the node whose next loops back and set it to null to remove the cycle.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.linkedlist.cycle.DetectRemoveCycle
```
