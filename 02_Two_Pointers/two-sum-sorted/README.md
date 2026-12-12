# two-sum-sorted

The converging-pointers engine. On a sorted array, a left and right pointer walk toward
each other: if the sum is too small move left up, too big move right down. Also shows the
pair-with-a-given-difference variant.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.twopointers.twosum.TwoSumSorted
```
