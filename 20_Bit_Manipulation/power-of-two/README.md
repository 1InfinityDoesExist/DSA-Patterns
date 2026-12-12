# power-of-two

A power of two has exactly one set bit, so clearing it with n & (n-1) gives zero: n > 0 && (n & (n-1)) == 0. The x>0 guard is essential because 0 and Integer.MIN_VALUE would otherwise lie (LC 231).

- Time: O(1)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bits.powertwo.PowerOfTwo
```
