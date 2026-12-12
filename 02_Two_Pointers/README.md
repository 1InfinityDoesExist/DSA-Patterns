# Two Pointers Pattern — Runnable Java Examples

Plain-Java algorithm demos for the Two Pointers pattern. Each module has a `main()` that
runs the algorithm on example inputs and prints a step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`); the modules are plain Java — no Spring web.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `two-sum-sorted` | Converging pair sum on a sorted array (LC 167) | O(n) | O(1) |
| `container-with-most-water` | Max area, move the shorter wall (LC 11) | O(n) | O(1) |
| `valid-palindrome` | Converging with a skip rule (LC 125, 680) | O(n) | O(1) |
| `three-sum` | Fix one, converge the rest, dedup (LC 15) | O(n^2) | O(1) extra |
| `trapping-rain-water` | Shorter side is safe (LC 42) | O(n) | O(1) |
| `sorted-squares` | Biggest square hides at an end (LC 977) | O(n) | O(n) output |
| `merge-and-intersection` | Two pointers across two sorted arrays (LC 88) | O(n + m) | O(n + m) |
| `same-direction-compaction` | Slow-write / fast-read partition (LC 26, 80, 283) | O(n) | O(1) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp three-sum/target/classes com.codivora.education.twopointers.threesum.ThreeSum
```

## PDF techniques covered

Converging pointers, container-with-most-water (why-move-the-shorter proof), same-direction
slow/fast compaction, valid palindrome with skip rule, 3Sum with the three dedup rules,
trapping rain water (shorter-side-is-safe), sorted squares, and two-array merge/intersection
— the STEP 1..9 problems from Chapter 2.
