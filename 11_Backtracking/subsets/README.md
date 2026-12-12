# subsets

Generate all subsets (LC 78) and all unique subsets with duplicate input (LC 90). Uses the
start-index template and records at every node. Subsets II sorts first, then skips a value
equal to its left neighbor at the same depth (`i > start && nums[i] == nums[i-1]`).

- Time: O(n·2ⁿ) (2ⁿ subsets, O(n) to copy each)
- Space: O(n) recursion depth

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.backtracking.subsets.Subsets
```
