# Hashing Pattern — Runnable Java Examples

Plain-Java algorithm demos for the Hashing pattern. Each module has a `main()` that runs the
algorithm on example inputs and prints a step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`); the modules are plain Java — no Spring web.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `two-sum-complement` | Complement lookup with a HashMap (LC 1) | O(n) | O(n) |
| `group-anagrams` | Grouping by a canonical key (LC 49) | O(n·k log k) | O(n·k) |
| `frequency-and-seen` | Frequency map + seen-before one-liners | O(n) | O(n) |
| `lru-cache` | HashMap + doubly linked list (LC 146) | O(1) get/put | O(capacity) |
| `hash-map-from-scratch` | Chaining, load factor, resize/rehash | O(1) amortized | O(n) |
| `open-addressing-map` | Linear probing, collisions resolved in-table | O(1) amortized | O(n) |
| `equals-hashcode-contract` | Break the contract and the entry vanishes | O(1) | O(n) |
| `rabin-karp` | Rolling hash substring search | O(n + m) avg | O(1) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp hash-map-from-scratch/target/classes \
  com.codivora.education.hashing.scratch.ChainingHashMap
```

## PDF techniques covered

Complement lookup (Two Sum), canonical-key grouping (Group Anagrams), frequency/seen-before
counting, the hash-table mechanism (key → hash → bucket), collision resolution by chaining and
by open addressing, load factor with resize/rehash (why O(1) is amortized), the hash-spreading
trick on power-of-two tables, the equals/hashCode contract, and the Rabin-Karp rolling hash.
The prefix-sum + HashMap combo (LC 560) lives in the Prefix Sum topic.
