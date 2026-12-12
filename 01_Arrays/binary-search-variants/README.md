# binary-search-variants

The binary-search family on sorted arrays: classic exact match, lower bound (first index
>= target), upper bound (first index > target), counting occurrences via bounds, and
search in a rotated sorted array. Uses the overflow-safe `mid = lo + (hi - lo) / 2`.

- Time: O(log n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.arrays.binarysearch.BinarySearchVariants
```
