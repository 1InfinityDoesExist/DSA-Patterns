# first-last-occurrence

First and last position of a target in a sorted array (LC 34). A match is a candidate,
not an exit: record it and keep pushing the boundary — left for first, right for last.
The loop's normal termination delivers the extreme match.

- Time: O(log n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.binarysearch.occurrence.FirstLastOccurrence
```
