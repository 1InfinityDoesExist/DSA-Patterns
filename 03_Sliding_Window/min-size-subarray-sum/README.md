# min-size-subarray-sum

Shortest subarray whose sum is at least the target. Grow the window to reach the target,
then shrink with a `while` (never an `if`) to squeeze out the minimum length. This only
works because the values are non-negative; negatives break the monotonic shrink and call
for prefix sums instead.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.slidingwindow.minsize.MinSizeSubarraySum
```
