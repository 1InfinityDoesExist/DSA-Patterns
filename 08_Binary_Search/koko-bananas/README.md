# koko-bananas

Binary search on the ANSWER space. Koko eating bananas (LC 875): the eating speeds form a
monotonic `false..true` feasibility line, so binary-search the first feasible speed. Ship
packages within D days (LC 1011) is the same skeleton over `[max(w) .. sum(w)]` with a
greedy simulation as the predicate.

- Time: O(n log(range))
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.binarysearch.koko.KokoBananas
```
