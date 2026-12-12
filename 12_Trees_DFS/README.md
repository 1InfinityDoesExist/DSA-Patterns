# Tree DFS — Runnable Java Examples

Plain-Java algorithm demos for the Tree DFS pattern. Each module is a self-contained Maven
module with a `main()` that runs the algorithm on example inputs and prints a step-by-step
trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`) but the modules are plain Java — no Spring web, no server.

The core question of every tree problem: *if my left and right subtrees told me their
answers, could I compute mine?* Two data directions — state flows DOWN as parameters
(running sums, bounds), answers flow UP as return values (heights, subtree summaries) — plus
one field for cross-node answers (diameter).

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `traversals` | pre/in/post recursive + iterative + Morris inorder | O(n) | O(h), Morris O(1) |
| `max-depth` | bottom-up height + balanced check with −1 sentinel (LC 104/110) | O(n) | O(h) |
| `path-sum` | state flows down; backtracking path list + COPY (LC 112/113) | O(n) | O(h) |
| `diameter` | return one arm, track the bend; max path sum (LC 543/124) | O(n) | O(h) |
| `lca` | post-order verdict recursion (LC 236) | O(n) | O(h) |
| `validate-bst` | top-down (low, high) range window (LC 98) | O(n) | O(h) |
| `serialize` | preorder + '#' null markers, mirror decode (LC 297) | O(n) | O(n) |
| `invert` | mirror by swapping children post-order (LC 226) | O(n) | O(h) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp diameter/target/classes \
  com.codivora.education.treedfs.diameter.Diameter
```

## PDF techniques covered

The three traversal orders (pre = copy/serialize, in = BST-sorted, post = combine
children's answers), recursive and iterative forms plus Morris O(1)-space inorder;
bottom-up return values (height, balanced with a −1 sentinel to stay O(n)); state flowing
down as parameters (path sum) with backtracking and copy-at-record; the return-one-arm /
track-the-bend split (diameter, and max path sum with negative-arm clamping); the LCA
post-order verdict; validate-BST via inherited (low, high) ranges rather than parent-child
compares; serialize/deserialize with null markers; and invert as a post-order child swap.
