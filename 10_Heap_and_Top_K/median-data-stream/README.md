# median-data-stream

Find the median from a data stream (LC 295) with two balanced heaps. `lo` is a MAX-heap of
the smaller half, `hi` a MIN-heap of the larger half. The add is unconditional and needs no
case analysis: push to `lo`, move `lo`'s max into `hi`, and if `hi` is now bigger move its
min back. Sizes differ by at most one, so the median sits at the roots.

- Time: add O(log n), findMedian O(1)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.heap.median.MedianDataStream
```
