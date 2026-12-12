# difference-array

The inverse of prefix sum: to add a value across a range in O(1), bump `diff[left] += v` and
`diff[right+1] -= v`. After all updates, one prefix-sum pass reconstructs the final array.
Applied to the corporate flight bookings problem (LC 1109).

- Update: O(1) each
- Build: O(n), Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.prefixsum.diffarray.DifferenceArray
```
