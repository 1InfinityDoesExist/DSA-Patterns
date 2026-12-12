# next-greater-element

Next greater element for every item in O(n) with a monotonic decreasing index stack.
While the newcomer beats the stack top, pop — the newcomer IS the popped element's answer.
"Greater" is strict (`>`), so equal values stay on the stack; leftovers get `-1`. Each
index is pushed once and popped at most once.

- Time: O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.stack.nextgreater.NextGreaterElement
```
