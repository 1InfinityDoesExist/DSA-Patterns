# trapping-rain-water

Water above each bar is `min(maxLeft, maxRight) - height`. Two pointers from both ends keep
running maxes; whichever side is shorter is the safe side to process, because its trapped
water is fully determined by the max already seen on that side.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.twopointers.rainwater.TrappingRainWater
```
