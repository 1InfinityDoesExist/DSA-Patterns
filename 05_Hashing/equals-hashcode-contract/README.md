# equals-hashcode-contract

Why overriding `equals` without `hashCode` silently loses map entries. A BrokenKey (equals
only) and a CorrectKey (both) are each used as a HashMap key: looking up an equal-but-new
BrokenKey returns null because the default hashCode routes it to a different bucket. The
contract: equal objects must return equal hash codes.

- Time: O(1) lookups
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.hashing.contract.EqualsHashCodeContract
```
