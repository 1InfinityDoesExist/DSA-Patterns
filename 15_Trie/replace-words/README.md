# replace-words

Replace Words (LC 648): given dictionary roots, replace each word by its shortest matching
root. Build a trie of the roots and walk each word, stopping at the FIRST `isEndOfWord` — that
is the shortest root. If a child is missing before any flag, no root matched and the word is
kept unchanged.

- Time: O(total characters in the sentence)
- Space: O(total characters in the roots)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.trie.replace.ReplaceWords
```
