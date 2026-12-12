# valid-palindrome

Converging pointers with a skip rule: ignore non-alphanumeric characters and compare
case-insensitively. Also includes the "valid palindrome after at most one deletion"
variant, which branches into two plain checks on the first mismatch.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.twopointers.palindrome.ValidPalindrome
```
