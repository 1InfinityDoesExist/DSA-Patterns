# rotated-array

Search in a rotated sorted array (LC 33) and find its minimum (LC 153). Cut anywhere and
at least one half is still perfectly sorted: decide which half via `a[lo] <= a[mid]`, then
range-check the target. For the minimum, compare `a[mid]` with the right end `a[hi]` — the
right end is never ambiguous.

- Time: O(log n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.binarysearch.rotated.RotatedArray
```
