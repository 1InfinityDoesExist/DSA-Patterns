# Prefix Sum Pattern — Runnable Java Examples

Plain-Java algorithm demos for the Prefix Sum pattern. Each module has a `main()` that runs
the algorithm on example inputs and prints a step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`); the modules are plain Java — no Spring web.

## Modules

| Module | Technique | Build | Query |
| --- | --- | --- | --- |
| `range-sum-immutable` | 1D build + O(1) range query (LC 303) | O(n) | O(1) |
| `subarray-sum-equals-k` | Prefix sum + HashMap of counts (LC 560) | O(n) | — |
| `difference-array` | O(1) range UPDATES, rebuild once (LC 1109) | O(1)/update | O(n) build |
| `two-d-prefix-sum` | Summed-area table, rectangle queries (LC 304) | O(m*n) | O(1) |
| `prefix-xor-subarrays` | Prefix-XOR queries and counting (LC 1310, 1442) | O(n) | O(1) |
| `contiguous-array` | First-index map, equal 0s/1s (LC 525) | O(n) | — |
| `subarrays-divisible-by-k` | Prefix remainder + count map (LC 974) | O(n) | — |
| `path-sum-iii` | Prefix map that climbs a tree (LC 437) | O(n) | — |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp two-d-prefix-sum/target/classes com.codivora.education.prefixsum.twod.TwoDPrefixSum
```

## PDF techniques covered

Pay-once-query-forever range sums, the subarray-sum-equals-k HashMap combo, the count-map vs
first-index-map distinction (Contiguous Array), divisible-by-K subarrays, the prefix map on a
tree (Path Sum III), the 2D summed-area table, the difference array (inverse: range updates),
and the prefix-XOR variant.
