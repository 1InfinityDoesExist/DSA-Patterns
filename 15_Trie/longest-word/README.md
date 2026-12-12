# longest-word

Longest Word in Dictionary (LC 720): the longest word that can be built one character at a time
where every prefix is also a word. Build a trie, then DFS descending only into children that
are themselves `isEndOfWord`, so every node on the path is a valid word. Ties break to the
lexicographically smallest.

- Time: O(total characters)
- Space: O(L) path buffer

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.trie.longestword.LongestWord
```
