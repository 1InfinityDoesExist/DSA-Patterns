# top-k-frequent

Top-K frequent elements (LC 347). Two patterns compose: a hash map builds element -> count,
then a size-K MIN-heap keyed on count keeps the K most frequent — evicting the weakest
whenever the heap grows past K. O(n log k), better than sorting all the counts.

- Time: O(n log k)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.heap.topk.TopKFrequent
```
