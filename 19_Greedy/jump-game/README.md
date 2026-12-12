# jump-game

Can you reach the last index? Track farthest = max(farthest, i + nums[i]) in a single pass; if i ever exceeds farthest you are stuck. Jump Game II counts minimum jumps by extending a window until exhausted (BFS on a number line). One growing number summarizes everything the past could do.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.greedy.jump.JumpGame
```
