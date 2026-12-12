# two-single-numbers

When two numbers appear once and all others twice, XOR everything yields a^b. Isolate any differing bit with diff & -diff, use it to partition the array into two groups, and XOR each group separately so a and b fall out (LC 260).

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.bits.twosingles.TwoSingleNumbers
```
