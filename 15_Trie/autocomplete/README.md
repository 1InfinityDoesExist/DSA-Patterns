# autocomplete

Autocomplete / prefix suggestions: walk to the prefix node in O(L), then DFS its subtree
collecting every `isEndOfWord` — the subtree IS the completion list, independent of dictionary
size. The a-to-z child scan yields the suggestions in sorted order; a limit variant returns a
top-K style dropdown slice.

- Time: O(L + number of matches)
- Space: O(L) path buffer

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.trie.autocomplete.Autocomplete
```
