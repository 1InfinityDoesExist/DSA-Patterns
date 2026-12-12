# lru-cache

The capstone: HashMap for O(1) lookup + a doubly-linked list for O(1) recency reordering and eviction. Front = most-recent, tail = least-recent. LC 146.

- Time: O(1) get/put
- Space: O(capacity)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.linkedlist.lru.LruCache
```
