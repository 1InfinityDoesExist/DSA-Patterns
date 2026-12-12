# decode-string

Decode string (LC 394) such as `3[a2[c]]` -> `accaccacc`. Use two stacks: one for the
pending repeat counts, one for the string built so far. On `[` push the current count and
segment and reset; on `]` pop, repeat the current segment, and append it back onto the
parent segment.

- Time: O(n) in the size of the decoded output
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.stack.decode.DecodeString
```
