# copy-random-pointer

Deep-copy a list where each node also has a random pointer. Interweave clones after originals, wire clone.random = original.random.next, then unweave -- O(1) extra space, no hash map. LC 138.

- Time: O(n)
- Space: O(1) extra

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.linkedlist.copyrandom.CopyRandomPointer
```
