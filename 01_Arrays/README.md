# Arrays Pattern — Runnable Java Examples

Plain-Java algorithm demos for the Arrays pattern. Each module is a self-contained
Maven module with a `main()` that runs the algorithm on example inputs and prints a
step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`,
Java 21, groupId `com.codivora.education`) but the modules are plain Java — no Spring
web, no server.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `write-pointer-partition` | Move zeroes, remove duplicates, remove element (write pointer) | O(n) | O(1) |
| `dutch-national-flag` | Sort 0/1/2 in one pass (low/mid/high) | O(n) | O(1) |
| `array-rotation` | Rotate by k via the reversal trick, reverse words | O(n) | O(1) |
| `merge-intervals` | Merge + insert intervals (sort then sweep) | O(n log n) | O(n) |
| `kadane-max-subarray` | Maximum subarray sum (Kadane) | O(n) | O(1) |
| `product-except-self` | Product of all others without division | O(n) | O(1) extra |
| `binary-search-variants` | Classic, lower/upper bound, rotated search | O(log n) | O(1) |
| `cyclic-sort` | Cyclic sort, find missing, find duplicates | O(n) | O(1) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp array-rotation/target/classes \
  com.codivora.education.arrays.rotation.ArrayRotation
```

## PDF techniques covered

Cost model (contiguity → O(1) index), in-place partitioning with a write pointer,
Dutch National Flag, the rotation/reversal trick, sort-then-sweep intervals, Kadane's
algorithm, product-except-self, binary search variants, and cyclic sort — the named
techniques from Chapter 1.
