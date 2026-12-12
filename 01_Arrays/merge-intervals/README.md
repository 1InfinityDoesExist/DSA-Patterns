# merge-intervals

Interval problems: sort by start, then sweep once. Overlap iff `current.start <= last.end`;
extend the end or push a new interval. Includes both merge-overlapping and insert-interval.

- Time: O(n log n) (dominated by the sort; the sweep is O(n))
- Space: O(n) for the output list

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.arrays.intervals.MergeIntervals
```
