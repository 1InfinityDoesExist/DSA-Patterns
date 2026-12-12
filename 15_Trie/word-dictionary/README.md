# word-dictionary

Add and Search Words (LC 211): search supports a `.` wildcard that matches any character. A
normal character walks one child; a `.` branches into every child recursively (trie +
backtracking) and succeeds if any branch completes the word.

- Time: O(L) for concrete words, up to O(26^dots · …) when wildcards branch
- Space: O(L) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.trie.dictionary.WordDictionary
```
