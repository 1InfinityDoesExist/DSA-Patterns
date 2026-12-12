# kth-largest

Kth largest element (LC 215) with a size-K MIN-heap. The heap's root is the weakest of the
current top K — the doorman, and the only bar a newcomer must clear. After streaming all n
elements the root is the Kth largest. Beats a full sort for large n and small K.

- Time: O(n log k)
- Space: O(k)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.heap.kthlargest.KthLargest
```
