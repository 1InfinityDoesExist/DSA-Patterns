# path-sum-iii

The subarray-sum-equals-k HashMap trick, lifted onto a binary tree. A DFS carries the
running root-to-node sum and a map of prefix-sum counts; each node adds
`counts[running - target]` downward paths. The map is decremented on the way back up so
sibling subtrees never see each other's prefixes.

- Time: O(n)
- Space: O(h) map depth plus recursion

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.prefixsum.pathsum.PathSumIii
```
