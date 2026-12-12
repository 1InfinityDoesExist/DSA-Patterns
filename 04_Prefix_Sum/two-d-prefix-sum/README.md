# two-d-prefix-sum

The summed-area table. Each cell stores the sum of the rectangle from the origin; any
sub-rectangle is then four table lookups via inclusion-exclusion:
`P[r2+1][c2+1] - P[r1][c2+1] - P[r2+1][c1] + P[r1][c1]`.

- Build: O(m*n), Space: O(m*n)
- Query: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.prefixsum.twod.TwoDPrefixSum
```
