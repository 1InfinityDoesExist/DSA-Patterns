# lowest-set-bit

x & -x isolates the lowest set bit: because -x = ~x + 1 keeps that lowest 1 aligned in both x and -x, ANDing keeps only it (12 & -12 = 4). Contrasted with x & (x-1) which clears the lowest set bit instead.

- Time: O(1)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bits.lowestbit.LowestSetBit
```
