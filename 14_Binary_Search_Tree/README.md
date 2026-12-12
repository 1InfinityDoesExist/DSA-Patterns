# Binary Search Tree — Runnable Java Examples

Plain-Java algorithm demos for the BST pattern. Each module is a self-contained Maven module
with a `main()` that runs the algorithm on example inputs and prints a step-by-step trace plus
edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`) but the modules are plain Java — no Spring web, no server.

One rule — **left subtree < node < right subtree**, for the ENTIRE subtree, not just the
children — and everything follows: sorted inorder, O(h) search/insert/delete, kth-smallest,
range queries, floor/ceil. The property is a tool to exploit: every comparison discards a
whole subtree. Cost is O(h): log n balanced, n degenerate.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `insert-search-delete` | one-path ops; delete's 3 cases + successor swap | O(h) | O(h) |
| `validate-bst` | (low, high) range window vs inorder-prev (LC 98) | O(n) | O(h) |
| `inorder-successor` | last-left-turn / last-right-turn walk (LC 285) | O(h) | O(1) |
| `kth-smallest` | iterative inorder, count and early exit (LC 230) | O(h + k) | O(h) |
| `range-sum` | prune subtrees outside [low, high] (LC 938) | O(h + count) | O(h) |
| `bst-from-sorted-array` | middle = root, recurse halves (LC 108) | O(n) | O(log n) |
| `floor-ceil` | walk down keeping the closest candidate | O(h) | O(1) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp validate-bst/target/classes \
  com.codivora.education.bst.validate.ValidateBst
```

## PDF techniques covered

The one-path O(h) search/insert; delete's three cases with the inorder-successor swap (min of
the right subtree, guaranteed an easy case); the validate-BST trap and its two correct fixes
(inherited (low, high) window with `long` bounds, or strictly-increasing inorder with a prev
pointer) plus the 10/5/12 counterexample; the inorder-is-sorted superpower behind kth-smallest
(count visits, early exit) and its kth-largest mirror; range-sum pruning of subtrees outside
the window; building a height-balanced BST from a sorted array (middle = root, binary search
run backwards); and floor/ceil (and successor/predecessor) as closest-candidate walks. The
O(h) vs log-n balance honesty (AVL / Red-Black, Java's TreeMap) is noted throughout.
