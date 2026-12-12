# permutations

All permutations (LC 46) via a `used[]` array over every unused element, plus the in-place
swap engine (swap-back IS the un-choose). Permutations II (LC 47) handles duplicates: sort,
then among equal values only the first unused one may start a branch at a level
(`nums[i] == nums[i-1] && !used[i-1]`).

- Time: O(n·n!) (n! leaves, O(n) to copy each)
- Space: O(n) recursion depth + used[]

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.backtracking.permutations.Permutations
```
