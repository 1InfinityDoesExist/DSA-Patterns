# subarray-count-atmost

Counting subarrays with a sliding window. When a window is valid, every subarray ending at
the right edge is also valid, so `count += right - left + 1`. "Exactly K" is computed as
`atMost(K) - atMost(K-1)`. Includes subarray-product-less-than-k (LC 713) and
subarrays-with-K-distinct (LC 992).

- Time: O(n)
- Space: O(k)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.slidingwindow.counting.SubarrayCountAtMost
```
