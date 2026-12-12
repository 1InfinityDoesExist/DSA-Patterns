# serialize

Serialize/Deserialize (LC 297): write the tree preorder, emitting `#` for every null child so
the string decodes to exactly one tree. Deserialize consumes the same preorder token stream,
treating `#` as the null base case. Serialize and deserialize are mirror images; a round-trip
re-serialize equals the original.

- Time: O(n) both directions
- Space: O(n) string + O(h) recursion

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treedfs.serialize.SerializeDeserialize
```
