# three-sum

Find all unique triplets summing to zero. Sort first, fix the smallest element with an
outer loop, then converge two pointers over the rest. Three dedup rules keep the output
unique: skip duplicate anchors, and skip duplicate left/right values after a hit.

- Time: O(n^2) (outer loop times a linear two-pointer sweep)
- Space: O(1) extra beyond the output

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.twopointers.threesum.ThreeSum
```
