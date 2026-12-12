# prefix-xor-subarrays

XOR is its own inverse, so a prefix-XOR table answers subarray-XOR queries just like prefix
sums answer subarray sums: `xor(l..r) = prefix[r+1] ^ prefix[l]`. The HashMap variant counts
subarrays whose XOR equals a target by looking up `runningXor ^ target`.

- Time: O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.prefixsum.prefixxor.PrefixXorSubarrays
```
