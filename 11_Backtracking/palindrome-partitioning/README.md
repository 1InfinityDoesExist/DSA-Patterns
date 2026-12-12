# palindrome-partitioning

Palindrome Partitioning (LC 131): cut the string so every piece is a palindrome. The choice
at each depth is where to make the next cut; a cut is only taken when the prefix
`text[start..end)` is a palindrome (the prune). Record the path when the cut reaches the end
of the string.

- Time: O(n·2ⁿ) (up to 2ⁿ⁻¹ cut positions)
- Space: O(n) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.backtracking.palindrome.PalindromePartitioning
```
