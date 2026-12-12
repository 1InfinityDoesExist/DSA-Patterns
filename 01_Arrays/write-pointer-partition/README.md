# write-pointer-partition

In-place partitioning with a write pointer: one pointer scans, another marks where the
next kept element lands. Covers move-zeroes-to-end, remove-duplicates-from-sorted, and
remove-element — all one pass, no extra array.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.arrays.partition.WritePointerPartition
```
