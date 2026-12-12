# subsets-bitmask

Each integer 0..2^n-1 encodes a subset: bit i on means element i is included. One counting loop enumerates the whole power set with no recursion - the same result as backtracking, a great second solution, and the backbone of bitmask DP (LC 78).

- Time: O(n * 2^n)
- Space: O(n * 2^n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bits.subsets.SubsetsBitmask
```
