# Heap & Top-K — Runnable Java Examples

Plain-Java algorithm demos for the Heap & Top-K pattern. Each module is a self-contained
Maven module with a `main()` that runs the algorithm on example inputs and prints a
step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`,
Java 21, groupId `com.codivora.education`) but the modules are plain Java — no Spring
web, no server.

The counter-intuitive core: to keep the K largest, hold a size-K MIN-heap — its root is
the weakest of the current top K (the doorman), the only bar a newcomer must clear.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `binary-heap` | Heap from scratch: sift up/down + O(n) heapify | push/pop O(log n) | O(n) |
| `heap-sort` | Build max-heap, park root at end, in place | O(n log n) | O(1) |
| `kth-largest` | Size-K min-heap doorman, LC 215 | O(n log k) | O(k) |
| `top-k-frequent` | Frequency map + size-K min-heap, LC 347 | O(n log k) | O(n) |
| `k-closest-points` | Size-K max-heap by distance, LC 973 | O(n log k) | O(k) |
| `merge-k-sorted-lists` | Min-heap of K heads, LC 23 | O(N log k) | O(k) |
| `median-data-stream` | Two balanced heaps, LC 295 | add O(log n) | O(n) |
| `task-scheduler` | Max-heap + cooldown queue, LC 621 | O(n log 26) | O(n) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp median-data-stream/target/classes \
  com.codivora.education.heap.median.MedianDataStream
```

## PDF techniques covered

The array-encoded complete tree (children at 2i+1/2i+2, parent at (i-1)/2), sift-up on
insert and sift-down on extract, bottom-up heapify in O(n), and heap sort in place. Then
the three compositions: the size-K opposite heap (Kth largest, top-K frequent, K closest
points), the heap-of-K-heads k-way merge, and the two-balanced-heaps streaming median with
its unconditional three-step add. Plus the max-heap-as-scheduler (task scheduler) and the
comparator note to use `Integer.compare` instead of subtraction to avoid overflow.
