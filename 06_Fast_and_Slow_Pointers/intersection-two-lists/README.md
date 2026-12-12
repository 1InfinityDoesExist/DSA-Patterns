# intersection-two-lists

LC 160. Walk a pointer down each list; at the end redirect it to the OTHER head. After one swap both have walked a+b+c, so they meet at the join (or both hit null when there is no intersection).

- Time: O(m+n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.fastslow.intersection.IntersectionTwoLists
```
