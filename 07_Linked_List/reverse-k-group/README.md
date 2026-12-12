# reverse-k-group

Reverse every full block of k nodes; a trailing partial block stays as-is. A dummy node and a groupPrev anchor keep the splicing clean. LC 25.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.linkedlist.kgroup.ReverseKGroup
```
