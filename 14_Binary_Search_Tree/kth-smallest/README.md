# kth-smallest

Kth smallest (LC 230): because inorder is sorted, run an iterative inorder with an explicit
stack, count visits, and stop at the kth pop — O(h + k), no full sort. The kth-largest mirror
walks right-first (reverse inorder).

- Time: O(h + k)
- Space: O(h) stack

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bst.kthsmallest.KthSmallest
```
