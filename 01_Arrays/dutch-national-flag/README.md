# dutch-national-flag

Sort an array of 0s, 1s and 2s in a single pass using three pointers (low, mid, high).
Zeros swap to the front, twos swap to the back, ones stay. Note the gotcha: after
swapping mid with high, do NOT advance mid — the swapped-in value is unexamined.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.arrays.dutchflag.DutchNationalFlag
```
