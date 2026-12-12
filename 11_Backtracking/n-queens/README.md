# n-queens

N-Queens (LC 51): place one queen per row. A square is safe only when its column, its
down-right diagonal (`row - col`) and its down-left diagonal (`row + col`) are all free —
tracked with three hash sets. Choose adds to all three; un-choose removes from all three.
Attacked squares are never entered, so whole sub-boards are never built.

- Time: ~O(n!) after pruning
- Space: O(n) for the three sets and recursion

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.backtracking.nqueens.NQueens
```
