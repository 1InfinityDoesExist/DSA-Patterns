# container-with-most-water

Maximize water between two vertical lines. Area is `width * min(left, right)`. Always move
the pointer at the shorter wall: the shorter wall caps the area, so moving the taller one
can never help. That proof is why the linear scan is correct.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.twopointers.container.ContainerWithMostWater
```
