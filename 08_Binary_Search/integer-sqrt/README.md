# integer-sqrt

Integer square root (LC 69): find the largest `m` with `m*m <= x`. This is answer-space
search in the mirror direction — feasibility flips `true..false`, so keep the LAST feasible
`m`. Overflow guard: cast `mid*mid` to `long`, because the check overflows long before
`lo + hi` would.

- Time: O(log x)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.binarysearch.sqrt.IntegerSqrt
```
