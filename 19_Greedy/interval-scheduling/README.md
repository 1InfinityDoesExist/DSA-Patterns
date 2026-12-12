# interval-scheduling

Maximum non-overlapping meetings by sorting on END time and taking the earliest-ending compatible interval. Why it is safe: finishing earliest leaves the most room for the future (the exchange argument). Includes the classic sort-by-START trap where one long early meeting blocks everything.

- Time: O(n log n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.greedy.scheduling.IntervalScheduling
```
