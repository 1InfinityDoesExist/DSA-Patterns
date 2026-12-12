# cycle-start

Floyd phase 2 (LC 142). After the meeting reset one pointer to head and walk both at speed 1; they collide at the cycle entrance. Proof: 2(x+y) = x+y+z+y gives x = z, so head->start distance equals meeting->start distance.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.fastslow.start.CycleStart
```
