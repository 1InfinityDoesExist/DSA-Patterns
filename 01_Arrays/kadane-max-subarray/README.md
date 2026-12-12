# kadane-max-subarray

Kadane's algorithm for the maximum contiguous subarray sum. Track a running `current`
sum; reset it when it goes negative because a negative prefix can only hurt what follows.
Also returns the winning window and handles the all-negative case.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.arrays.kadane.KadaneMaxSubarray
```
