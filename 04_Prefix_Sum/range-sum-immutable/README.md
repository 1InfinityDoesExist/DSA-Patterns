# range-sum-immutable

Build a prefix table once (`prefix[i]` = sum of the first i elements), then answer any range
sum in O(1) as `prefix[right+1] - prefix[left]`. The size-(n+1) table with a leading zero is
the convention that makes the off-by-one disappear.

- Build: O(n), Space: O(n)
- Query: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.prefixsum.rangesum.RangeSumImmutable
```
