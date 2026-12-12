# longest-repeating-char-replacement

Longest window that becomes all-one-character after at most k replacements. A window is
valid while `windowSize - maxFreq <= k`. maxFreq is never decreased, which is the subtle
trick that keeps the answer correct while the whole thing stays O(n).

- Time: O(n)
- Space: O(1) (26-slot count array)

## Run

```bash
mvn -q -o compile
java -cp target/classes \
  com.codivora.education.slidingwindow.replacement.LongestRepeatingCharReplacement
```
