# subarrays-divisible-by-k

Count subarrays whose sum is divisible by k. Two prefixes with the same remainder mod k
bracket a divisible subarray, so count matching remainders in a HashMap. Negative sums are
normalized with `((r % k) + k) % k` so remainders stay in `[0, k)`.

- Time: O(n)
- Space: O(k)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.prefixsum.divisible.SubarraysDivisibleByK
```
