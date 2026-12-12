# single-number

XOR the whole array: equal values cancel (x^x=0, x^0=x, order-free) so the loner survives - O(1) space where a HashSet needs O(n). Also Missing Number (XOR indices with values, LC 268) and the single-among-triples per-bit mod-3 count (LC 137).

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bits.single.SingleNumber
```
