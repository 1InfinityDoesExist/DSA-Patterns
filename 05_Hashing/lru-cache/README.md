# lru-cache

An LRU cache with O(1) get and put. A HashMap gives O(1) key lookup; a doubly linked list
keeps recency order so the least-recently-used node (at the tail) is evicted in O(1) when the
cache is full. Every access moves its node to the front.

- Time: O(1) per get/put
- Space: O(capacity)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.hashing.lru.LruCache
```
