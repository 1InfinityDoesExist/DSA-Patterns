# rabin-karp

Substring search with a rolling hash. Hash the pattern and the first window, then slide: drop
the leaving character and add the entering one in O(1) using modular arithmetic. On a hash
match, verify the actual characters to reject collisions. Uses a large prime modulus.

- Time: O(n + m) average, O(n·m) worst case (adversarial collisions)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.hashing.rabinkarp.RabinKarp
```
