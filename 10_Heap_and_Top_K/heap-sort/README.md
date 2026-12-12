# heap-sort

Heap sort: build a max-heap in place, then repeatedly swap the root with the last live
slot, shrink the heap, and sift the new root down. The sorted tail grows from the right.
A max-heap yields ascending output. In place (O(1) extra) with a guaranteed O(n log n)
bound, but not stable.

- Time: O(n log n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.heap.heapsort.HeapSort
```
