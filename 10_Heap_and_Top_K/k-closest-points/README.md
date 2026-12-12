# k-closest-points

K closest points to the origin (LC 973) with a size-K MAX-heap keyed on squared distance.
The heap's root is the farthest point kept so far; a nearer newcomer evicts it. Squared
distance avoids floating point, and the comparator uses `Integer.compare` (never `a - b`)
to avoid overflow. O(n log k).

- Time: O(n log k)
- Space: O(k)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.heap.kclosest.KClosestPoints
```
