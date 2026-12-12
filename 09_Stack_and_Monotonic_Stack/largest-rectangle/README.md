# largest-rectangle

Largest rectangle in a histogram (LC 84) — the boss level. Keep an increasing index stack;
when a shorter bar arrives it ends the reign of every taller bar. On each pop the rectangle
is known exactly: `height = popped`, `width = i - newTop - 1` (or `i` if the stack is
empty). A sentinel bar of height 0 at `i = n` flushes the survivors.

- Time: O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.stack.histogram.LargestRectangle
```
