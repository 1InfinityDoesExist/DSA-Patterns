# exact-search

Classic binary search for an exact value in a sorted array. Inclusive range `[lo, hi]`,
mid +/- 1 updates, overflow-safe `mid = lo + (hi - lo) / 2`. Prints every probe.

- Time: O(log n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.binarysearch.exact.ExactSearch
```
