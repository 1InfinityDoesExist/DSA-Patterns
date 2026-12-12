# Binary Search — Runnable Java Examples

Plain-Java algorithm demos for the Binary Search pattern. Each module is a self-contained
Maven module with a `main()` that runs the algorithm on example inputs and prints a
step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`,
Java 21, groupId `com.codivora.education`) but the modules are plain Java — no Spring
web, no server.

One template rules them all: on the TRUE side keep mid (`hi = mid`), on the FALSE side
step past (`lo = mid + 1`); use the overflow-safe `mid = lo + (hi - lo) / 2`.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `exact-search` | Classic exact match, inclusive range mid+-1 | O(log n) | O(1) |
| `lower-upper-bound` | lower_bound / upper_bound, count occurrences | O(log n) | O(1) |
| `first-last-occurrence` | First & last position, LC 34 | O(log n) | O(1) |
| `rotated-array` | Search rotated (LC 33) + find min (LC 153) | O(log n) | O(1) |
| `search-2d-matrix` | Flatten (LC 74) + staircase walk (LC 240) | O(log(mn)) / O(m+n) | O(1) |
| `koko-bananas` | Binary search on the answer (LC 875, LC 1011) | O(n log range) | O(1) |
| `integer-sqrt` | Integer sqrt, keep last feasible (LC 69) | O(log x) | O(1) |
| `peak-element` | Find a peak via local slope, LC 162 | O(log n) | O(1) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp koko-bananas/target/classes \
  com.codivora.education.binarysearch.koko.KokoBananas
```

## PDF techniques covered

The overflow-safe boundary template, exact match, lower/upper bound and occurrence
counting, first/last occurrence (a match is a candidate not an exit), rotated-array
search and find-minimum (one half is always sorted / compare with the right end),
2-D matrix search by flattening plus the staircase walk, binary search on the answer
space with a monotonic feasibility predicate (Koko, ship capacity), integer sqrt as
the mirror direction (keep last feasible), and peak finding by reading the local slope.
