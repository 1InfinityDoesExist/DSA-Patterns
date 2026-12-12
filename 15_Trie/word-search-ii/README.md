# word-search-ii

Word Search II (LC 212): find all dictionary words hidden in a letter grid. Build ONE trie of
the dictionary and DFS the grid while walking the trie in lockstep — a cell whose letter has no
matching trie child prunes the entire direction instantly, so all words are checked at once.
The word is stored on its end node and nulled after recording (dedup); the visited cell is
flipped to '#' and restored (choose / explore / un-choose).

- Time: O(cells × 4^maxWordLen) heavily pruned by the trie
- Space: O(total characters in the dictionary)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.trie.wordsearch.WordSearchII
```
