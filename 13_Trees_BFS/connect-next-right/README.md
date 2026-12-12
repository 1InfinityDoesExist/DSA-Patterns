# connect-next-right

Populate next-right pointers II (LC 117) in O(1) extra space. Once a level is linked by its
`next` pointers it IS a linked list, so walk it with a single pointer; a throwaway dummy head
plus a tail pointer strings the level below via `tail.next = child`. Works on general trees
with missing children (the perfect-tree shortcut of LC 116 does not).

- Time: O(n)
- Space: O(1) extra (no queue)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treebfs.connect.ConnectNextRight
```
