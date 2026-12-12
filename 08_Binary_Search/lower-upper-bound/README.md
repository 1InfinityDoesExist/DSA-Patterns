# lower-upper-bound

`lower_bound` (first index with `a[i] >= t`) and `upper_bound` (first index with
`a[i] > t`) on the half-open `[lo, hi)` template. `count = upper - lower`. The true side
keeps mid (`hi = mid`); the false side steps past (`lo = mid + 1`).

- Time: O(log n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.binarysearch.bounds.LowerUpperBound
```
