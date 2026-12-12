# merge-intervals

Merge overlapping intervals by sorting on START, then sweeping with one running interval whose end extends whenever the next interval overlaps. The sibling of interval scheduling: same objects, different sort key for a different goal.

- Time: O(n log n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.greedy.merge.MergeIntervals
```
