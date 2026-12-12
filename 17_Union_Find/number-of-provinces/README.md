# number-of-provinces

Number of Provinces (LC 547). The input already IS an adjacency matrix: `isConnected[i][j] == 1`
means cities i and j are directly connected. Union every such pair, then the number of provinces
is the number of distinct roots left — the DSU `count` after all unions. This is the classic
"count connected components" answered by Union-Find instead of DFS.

- Time: O(n²·α(n))
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.unionfind.provinces.NumberOfProvinces
```
