# edit-distance

Minimum insert/delete/replace to turn a into b — LCS's three-decision sibling. Match is a free diagonal; mismatch is 1+min(delete, insert, replace). Prints the full table for horse -> ros = 3.

- Time: O(m * n)
- Space: O(n) two rows

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.edit.EditDistance
```
