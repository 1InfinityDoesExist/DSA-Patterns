# word-ladder

Word Ladder (LC 127) is a hidden shortest-path problem. The words are nodes and two words are
neighbors if they differ by exactly one letter, so the shortest transformation sequence is just
BFS on that implicit graph. We generate neighbors by trying all 26 letters at each position
(cheaper than comparing every pair) and stop at the first time BFS reaches the end word — first
touch in BFS is a shortest path.

- Time: O(N·L·26) where N = words, L = word length
- Space: O(N·L)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.graphs.wordladder.WordLadder
```
