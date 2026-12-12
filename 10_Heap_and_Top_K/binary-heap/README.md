# binary-heap

A binary min-heap implemented from scratch over an array. `push` appends and sifts up;
`pop` moves the last element to the root and sifts down; both walk one root-to-leaf path,
so O(log n). The array constructor heapifies bottom-up in O(n). Index math: children of
`i` at `2i+1` and `2i+2`, parent at `(i-1)/2`.

- Time: push/pop O(log n), peek O(1), heapify O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.heap.binaryheap.BinaryHeap
```
