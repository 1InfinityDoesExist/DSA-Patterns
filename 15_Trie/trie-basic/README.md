# trie-basic

A trie built from scratch (LC 208): each node holds a 26-slot children array and an
`isEndOfWord` flag; the character lives on the edge (child index), not in the node. Insert,
search, and startsWith are each one O(word length) walk — search checks the flag, startsWith
just needs arrival. Delete unmarks the flag then prunes childless non-word nodes bottom-up so
shared prefixes survive.

- Time: O(L) per operation, independent of dictionary size
- Space: O(total characters × 26)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.trie.basic.Trie
```
