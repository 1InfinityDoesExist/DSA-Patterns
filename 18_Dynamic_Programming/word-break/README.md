# word-break

Can s be segmented into dictionary words? dp[i]=some dp[j] is true and s[j..i) is a word. 1-D DP where the transition scans backward; includes the catsandog non-breakable trap.

- Time: O(n^2 * L)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.dp.wordbreak.WordBreak
```
