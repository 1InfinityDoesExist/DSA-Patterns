# subarray-sum-equals-k

Count subarrays summing to k. A running prefix sum plus a HashMap of how many times each
prefix value has appeared: at each index the number of valid subarrays ending here equals
how often `running - k` was seen. Seeding the map with `{0: 1}` handles prefixes from index 0.

- Time: O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.prefixsum.subarraysum.SubarraySumEqualsK
```
