# topological-sort

Ordering a DAG two ways. Kahn's algorithm is BFS with a twist: compute in-degrees, queue every
in-degree-0 node, and repeatedly remove them, decrementing neighbors and queuing new zeros. If
you finish having processed fewer than V nodes, the leftovers form a cycle — cycle detection
free of charge. The second way falls straight out of DFS: a node only finishes after everything
it points to has finished, so listing nodes in reverse finish order is a valid topological
order. Both work only on a DAG.

- Time: O(V+E)
- Space: O(V)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.graphs.topo.TopologicalSort
```
