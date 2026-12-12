# fixed-window-max-sum

A fixed-size window of width k slides by one: add the entering element, drop the leaving
element, keep the running sum. Turns the naive O(n*k) recompute into a single O(n) pass.
Also derives the max-average variant.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.slidingwindow.fixedwindow.FixedWindowMaxSum
```
