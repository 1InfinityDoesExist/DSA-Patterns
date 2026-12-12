# monotonic-deque-window-max

Maximum of every window of size k. A deque of indices is kept in decreasing value order:
the front is always the current window max. Each index is pushed and popped at most once,
so the whole scan is O(n) rather than O(n*k).

- Time: O(n)
- Space: O(k)

## Run

```bash
mvn -q -o compile
java -cp target/classes \
  com.codivora.education.slidingwindow.dequemax.MonotonicDequeWindowMax
```
