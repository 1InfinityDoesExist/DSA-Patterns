# Fast & Slow Pointers — Runnable Java Examples

Plain-Java algorithm demos for Floyd's tortoise-and-hare pattern. Each module is a
self-contained Maven module with a `main()` that runs the algorithm on example inputs
and prints a step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`,
Java 21, groupId `com.codivora.education`) but the modules are plain Java — no Spring
web, no server.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `cycle-detection` | Floyd cycle detection, LC 141 | O(n) | O(1) |
| `cycle-start` | Find cycle start, LC 142 (x = z proof) | O(n) | O(1) |
| `cycle-length` | Measure the loop: park one, lap the other | O(n) | O(1) |
| `middle-of-list` | Middle in one pass, LC 876 (first vs second) | O(n) | O(1) |
| `remove-nth-from-end` | k-apart fixed gap + dummy, LC 19 | O(n) | O(1) |
| `happy-number` | Floyd on a value sequence, LC 202 | bounded | O(1) |
| `palindrome-linked-list` | Middle + reverse-half + compare, LC 234 | O(n) | O(1) |
| `intersection-two-lists` | Swap heads, LC 160 | O(m+n) | O(1) |
| `find-the-duplicate` | Array read as index->value list, LC 287 | O(n) | O(1) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp cycle-start/target/classes \
  com.codivora.education.fastslow.start.CycleStart
```

## PDF techniques covered

Detection (relative-speed argument, reference vs value equality, the double null
guard), the phase-2 `x = z` proof for the cycle start, cycle length by parking and
lapping, the one-pass middle (odd vs even), the fixed-gap remove-k-th cousin with a
dummy node, Happy Number as Floyd-on-values, palindrome as middle+reverse+compare,
intersection via the head swap, and Find-the-Duplicate as the array-is-a-linked-list
disguise — the named techniques from the Fast & Slow Pointers chapter.
