# reverse-list

Reverse a singly linked list two ways. Iterative uses the 3-pointer dance (save next FIRST, rewire, advance). Recursive reverses the tail then flips the back link. LC 206.

- Time: O(n)
- Space: O(1) iterative, O(n) recursive stack

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.linkedlist.reverse.ReverseList
```
