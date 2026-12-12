# merge-two-sorted

Merge two sorted lists by splicing existing nodes onto a dummy head, then append the leftover tail. Stable (A wins ties). LC 21.

- Time: O(m+n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.linkedlist.merge.MergeTwoSorted
```
