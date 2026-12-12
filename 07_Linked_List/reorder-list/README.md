# reorder-list

L0->Ln->L1->Ln-1->... Compose three tools: find the middle (slow/fast), reverse the second half, then weave the two halves together. LC 143.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.linkedlist.reorder.ReorderList
```
