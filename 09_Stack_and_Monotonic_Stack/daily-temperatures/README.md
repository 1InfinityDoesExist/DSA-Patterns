# daily-temperatures

Daily temperatures (LC 739): days until a warmer day. It is the next-greater loop verbatim,
but the answer is a distance — `ans[day] = i - day` on each pop — which is exactly why the
stack stores indices, not values.

- Time: O(n)
- Space: O(n)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.stack.temperatures.DailyTemperatures
```
