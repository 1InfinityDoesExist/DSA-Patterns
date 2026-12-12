# lca

Lowest Common Ancestor (LC 236): a post-order verdict recursion. Return the node when it is
null, p, or q; recurse both sides; if both sides report a non-null find, this node is the
meeting point; otherwise forward whichever side was non-null. Handles the case where one node
is an ancestor of the other.

- Time: O(n)
- Space: O(h) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.treedfs.lca.LowestCommonAncestor
```
