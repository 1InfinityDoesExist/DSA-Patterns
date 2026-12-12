# diameter

Diameter (LC 543) and Max Path Sum (LC 124) share one senior move: the value returned to the
parent and the answer are different quantities. Each node RETURNS one arm (`1 + max(L, R)` /
`val + max(L, R)`) because a parent can extend only one side, but UPDATES a field with the
bend through the node (`L + R` / `val + L + R`). Max path sum clamps negative arms to 0.

- Time: O(n)
- Space: O(h) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treedfs.diameter.Diameter
```
