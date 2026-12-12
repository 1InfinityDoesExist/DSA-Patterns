# task-scheduler

Task scheduler (LC 621): the fewest CPU intervals to run all tasks given a cooldown `n`
between two runs of the same task. A max-heap greedily runs the most frequent ready task
each slot; the task then waits in a cooldown queue until `time + n`, when it returns to the
heap. When nothing is ready the slot is idle. The heap acts as a scheduler.

- Time: O(total intervals) with O(log 26) heap ops
- Space: O(26)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.heap.scheduler.TaskScheduler
```
