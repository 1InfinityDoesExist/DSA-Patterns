# longest-substring-no-repeat

A variable window that grows the right edge and jumps the left edge past the previous
occurrence of a repeated character. A last-seen map gives O(1) jumps; the guard
`lastSeen >= left` stops the left pointer from ever moving backwards.

- Time: O(n)
- Space: O(min(n, alphabet))

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.slidingwindow.norepeat.LongestSubstringNoRepeat
```
