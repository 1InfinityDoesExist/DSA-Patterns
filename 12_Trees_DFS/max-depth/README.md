# max-depth

Max depth (LC 104) as a bottom-up post-order height: `1 + max(left, right)`, null = 0. The
balanced check (LC 110) reuses the same pass but returns `-1` as an unbalanced sentinel so it
short-circuits and stays a single O(n) traversal instead of O(n^2).

- Time: O(n)
- Space: O(h) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treedfs.maxdepth.MaxDepth
```
