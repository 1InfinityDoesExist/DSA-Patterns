# word-search

Word Search (LC 79): DFS from every cell, matching the word letter by letter across the 4
neighbours. Choose = mark the current cell `'#'` so a path can't reuse it; un-choose =
restore the original letter on the way back. Prune the instant `board[r][c]` differs from
the expected character (dead prefix).

- Time: O(m·n·4ᴸ) where L = word length
- Space: O(L) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.backtracking.wordsearch.WordSearch
```
