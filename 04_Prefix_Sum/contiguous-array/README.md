# contiguous-array

Longest subarray with equal 0s and 1s. Treat 0 as -1 so a balanced subarray has running
sum zero; the first time each balance appears, store its index, and any later repeat gives a
candidate length. This is the FIRST-index map (for longest), not the count map (for counting).

- Time: O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.prefixsum.contiguous.ContiguousArray
```
