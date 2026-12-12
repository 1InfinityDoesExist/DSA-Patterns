# two-sum-complement

Two Sum on an unsorted array in one pass: for each value, look up its complement
`target - value` in a HashMap of already-seen values. The map turns the O(n^2) brute force
into O(n) by trading time for space.

- Time: O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.hashing.twosum.TwoSumComplement
```
