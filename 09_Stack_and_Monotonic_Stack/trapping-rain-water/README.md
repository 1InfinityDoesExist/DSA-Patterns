# trapping-rain-water

Trapping rain water (LC 42), stack solution. Keep a decreasing stack of wall indices; when
a taller bar arrives it closes one or more basins. Each popped bar is a basin floor, and
the water added is `width * (min(leftWall, rightWall) - floor)`.

- Time: O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.stack.rainwater.TrappingRainWater
```
