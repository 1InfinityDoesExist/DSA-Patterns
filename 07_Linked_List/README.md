# Linked List — Runnable Java Examples

Plain-Java algorithm demos for the Linked List pattern. Each module is a self-contained
Maven module with a `main()` that runs the algorithm on example inputs and prints a
step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`,
Java 21, groupId `com.codivora.education`) but the modules are plain Java — no Spring
web, no server.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `reverse-list` | Reverse iterative + recursive, LC 206 | O(n) | O(1) / O(n) |
| `reverse-k-group` | Reverse in k-groups, LC 25 | O(n) | O(1) |
| `detect-remove-cycle` | Detect + unlink a cycle, LC 142 | O(n) | O(1) |
| `merge-two-sorted` | Splice onto a dummy head, LC 21 | O(m+n) | O(1) |
| `add-two-numbers` | Digit-by-digit with carry, LC 2 | O(max(m,n)) | O(max(m,n)) |
| `reorder-list` | Middle + reverse-half + weave, LC 143 | O(n) | O(1) |
| `lru-cache` | HashMap + doubly-linked list, LC 146 | O(1) | O(cap) |
| `copy-random-pointer` | Interweave/unweave clones, LC 138 | O(n) | O(1) extra |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp lru-cache/target/classes \
  com.codivora.education.linkedlist.lru.LruCache
```

## PDF techniques covered

The dummy/sentinel-node habit, the 3-pointer reversal engine (iterative and recursive),
reverse-in-k-groups, cycle detect-and-remove, merge two sorted lists, add-two-numbers
with carry, the reorder composition (middle + reverse + weave), the LRU capstone
(HashMap + doubly-linked list), and copy-list-with-random-pointer via interweaving —
the named techniques from the Linked List chapter.
