# cyclic-sort

When values are a permutation of 1..n (or 0..n), each value has a known home index, so
you can sort in O(n) by swapping each value to `value - 1`. The same placement idea finds
the missing number and the duplicates without extra space.

- Time: O(n) (each swap places one element permanently)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.arrays.cyclicsort.CyclicSort
```
