# add-two-numbers

Digits stored least-significant-first. Walk both lists together carrying overflow; a dummy head plus a carry-only final step handle length growth. LC 2.

- Time: O(max(m,n))
- Space: O(max(m,n)) output

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.linkedlist.addtwo.AddTwoNumbers
```
