# gas-station

A feasibility total (total surplus >= 0 means a start exists) separated from a local walk that restarts the candidate start whenever the running tank goes negative. Safe because any start inside a failing window arrives at the failure point with even less fuel.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.greedy.gas.GasStation
```
