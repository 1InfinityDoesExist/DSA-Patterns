# bit-operations

An int treated as 32 flags with the check/set/clear/toggle quartet: GET n & (1<<i), SET n | (1<<i), CLEAR n & ~(1<<i), TOGGLE n ^ (1<<i). Includes the x & 1 odd/even test and shows toggle is its own inverse.

- Time: O(1) per operation
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bits.ops.BitOperations
```
