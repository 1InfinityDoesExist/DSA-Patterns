# hash-map-from-scratch

A hash map built from the ground up with separate chaining. Shows the full mechanism: spread
the key's hashCode, mask to a power-of-two bucket index, chain colliding entries in a linked
list, and resize (double the table and rehash) once the load factor passes 0.75 — which is why
appends are O(1) amortized. Prints the live bucket layout.

- Time: O(1) amortized get/put
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.hashing.scratch.ChainingHashMap
```
