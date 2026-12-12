# search-2d-matrix

Two matrix searches. LC 74 (each row starts above the previous row's end) is one folded
sorted list — flatten with `k -> (k/cols, k%cols)` and run the plain template in
O(log(m*n)). LC 240 (rows and columns each sorted, but not one global list) is the
staircase walk from the top-right corner in O(m+n).

- Time: O(log(m*n)) flattened, O(m+n) staircase
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.binarysearch.matrix.Search2dMatrix
```
