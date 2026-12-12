# accounts-merge

Accounts Merge (LC 721). Two accounts belong to the same person if they share any email. Give
each distinct email an integer id, then within every account union all its emails together (so
transitively-linked emails end up in one set). Group the emails by their DSU root, sort each
group, and prefix the owner's name. Union-Find handles the transitive merging that makes the
naive pairwise approach painful.

- Time: O(N·α(N) + N log N) for the per-group sort, N = total emails
- Space: O(N)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.unionfind.accounts.AccountsMerge
```
