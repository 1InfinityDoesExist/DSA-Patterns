# sorted-squares

Square a sorted array (that may contain negatives) and keep it sorted. The largest square
is always at one of the two ends, so compare ends and fill the output from the back forward
with two pointers — no re-sort needed.

- Time: O(n)
- Space: O(n) for the output

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.twopointers.sortedsquares.SortedSquares
```
