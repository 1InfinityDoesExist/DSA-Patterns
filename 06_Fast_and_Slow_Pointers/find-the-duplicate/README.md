# find-the-duplicate

LC 287. Read index i as a node whose next is nums[i]. Values in 1..n force a cycle whose entrance is the duplicated value. Floyd phase 1 + phase 2, no mutation, O(1) space.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.fastslow.duplicate.FindTheDuplicate
```
