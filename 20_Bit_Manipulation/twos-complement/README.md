# twos-complement

How negatives are stored: -x = ~x + 1, the top bit is the sign, exactly one zero. Shows arithmetic >> (sign-preserving) vs logical >>> (zero-fill) and why looping >> over a negative never ends, the sign-extension widening trap (byte -1 & 0xFF), MIN_VALUE having no positive twin, and shift counts wrapping mod 32.

- Time: O(1)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bits.twoscomplement.TwosComplement
```
