# Union-Find — Runnable Java Examples

Plain-Java algorithm demos for the Union-Find (Disjoint Set Union) pattern. Each module is a
self-contained Maven module with a `main()` that runs the algorithm on example inputs and prints
a step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`) but the modules are plain Java — no Spring web, no server.

Union-Find models a forest: `parent[i]` points at i's parent and each tree's root is the group's
representative. `find(x)` climbs to the root; `x` and `y` are in the same set iff they share a
root. Two tricks make it almost O(1) amortized: **path compression** (on the way up, re-point
every node straight at the root) and **union by rank/size** (hang the smaller tree under the
larger so trees stay shallow). Its killer app is the edge that closes a loop — if two endpoints
already share a root, adding that edge makes a cycle.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `dsu-basic` | path compression + union by rank & by size | ~O(α(n)) per op | O(n) |
| `number-of-provinces` | union adjacency matrix, count roots (LC 547) | O(n²·α) | O(n) |
| `redundant-connection` | first edge whose endpoints share a root (LC 684) | O(E·α) | O(n) |
| `accounts-merge` | union emails by owner, group by root (LC 721) | O(N·α·sort) | O(N) |
| `number-of-islands-ii` | streaming union of added land cells (LC 305) | O(k·α) | O(rows·cols) |
| `kruskal-mst` | sort edges, add if union says no cycle | O(E log E) | O(V) |
| `detect-cycle-undirected` | union edges; both-already-joined ⇒ cycle | O(E·α) | O(V) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp dsu-basic/target/classes com.codivora.education.unionfind.dsu.DisjointSet
```

## PDF techniques covered

The forest model and the parent array; `find` climbing to the root and why naive is O(n); union
linking roots and how naive union builds tall trees; the two optimizations — union by rank/size
(small under big) and path compression (the key trick, flattening the tree) — giving near-O(α(n))
amortized; the cycle insight (union of two already-connected nodes = a loop) powering Redundant
Connection and undirected cycle detection; Number of Provinces as counting distinct roots after
unioning a friendship matrix; Accounts Merge as unioning emails that share an account then
grouping by root; Number of Islands II as the streaming version where each added cell unions with
its land neighbors; and Kruskal's MST where union-find is the cycle guard as edges are added
cheapest-first.
