# at-most-k-distinct

Longest substring containing at most K distinct characters. A frequency map tracks the
distinct count; whenever it exceeds K the window shrinks from the left until valid again.
The map size is the live distinct count.

- Time: O(n)
- Space: O(k)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.slidingwindow.atmostk.AtMostKDistinct
```
