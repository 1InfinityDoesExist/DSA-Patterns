# count-set-bits

Kernighan's trick: n &= (n-1) erases the lowest set bit, so the loop runs once per set bit rather than once per bit position. Traces 13 down to zero, is sign-safe on negatives, and shows the Counting Bits DP dp[i]=dp[i & (i-1)]+1 (LC 338).

- Time: O(popcount)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bits.kernighan.CountSetBits
```
