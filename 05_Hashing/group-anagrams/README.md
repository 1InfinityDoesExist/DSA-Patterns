# group-anagrams

Group words that are anagrams of each other. Anagrams share a canonical key — the sorted
characters (O(k log k)) or a 26-slot letter-count signature (O(k)). A HashMap keyed by that
signature collects each group.

- Time: O(n·k log k) with the sorted key (O(n·k) with the counting key)
- Space: O(n·k)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.hashing.anagrams.GroupAnagrams
```
