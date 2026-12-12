# merge-and-intersection

Two pointers walking two sorted arrays at once: merge them into one sorted array, compute a
deduplicated intersection, and the in-place merge (LC 88) that fills from the back so it
never overwrites unread values.

- Time: O(n + m)
- Space: O(n + m) for merge/intersection; O(1) for the in-place merge

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.twopointers.merge.MergeAndIntersection
```
