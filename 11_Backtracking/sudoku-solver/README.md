# sudoku-solver

Sudoku Solver (LC 37): scan for the first empty cell, try digits 1-9, and recurse. A
candidate is pruned when it already appears in the same row, column, or 3x3 box. When a
branch dead-ends the recursion returns false, the cell is reset to `'.'` (un-choose), and
the next digit is tried.

- Time: exponential in the number of blanks (heavily pruned in practice)
- Space: O(1) extra (solves the board in place)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.backtracking.sudoku.SudokuSolver
```
