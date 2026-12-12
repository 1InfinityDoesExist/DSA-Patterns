# number-of-islands-ii

Number of Islands II (LC 305), the streaming version that DFS handles badly and Union-Find nails.
Land appears one cell at a time. Each `addLand` increments the island count, then for every
already-land neighbor it unions — and each successful union means two islands just fused, so the
count drops by one. After each operation we record the current island count. This is why the PDF
says Union-Find shines when edges arrive incrementally.

- Time: O(k·α(rows·cols)) for k additions
- Space: O(rows·cols)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.unionfind.islandsii.NumberOfIslandsII
```
