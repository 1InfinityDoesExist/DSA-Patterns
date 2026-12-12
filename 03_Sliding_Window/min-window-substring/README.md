# min-window-substring

The smallest window of `s` that contains all characters of `t` (with multiplicity). A
need map plus a have counter track when the window is valid; the rhythm is inverted —
grow to become valid, then shrink while still valid to minimize.

- Time: O(n)
- Space: O(alphabet)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.slidingwindow.minwindow.MinWindowSubstring
```
