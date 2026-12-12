# open-addressing-map

The other collision-resolution strategy: open addressing with linear probing. Instead of
chaining, a collision walks to the next free slot in the same array. It has no per-entry list
overhead but needs a tighter load factor (here 0.5) and resizes by rehashing every entry.

- Time: O(1) amortized get/put
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.hashing.openaddressing.LinearProbingMap
```
