# same-direction-compaction

Same-direction two pointers: a fast pointer reads while a slow pointer writes the kept
prefix. Shown as remove-duplicates-keeping-at-most-two (LC 80) and a generic
partition-by-predicate that segregates elements around a boundary in one pass.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.twopointers.compaction.SameDirectionCompaction
```
