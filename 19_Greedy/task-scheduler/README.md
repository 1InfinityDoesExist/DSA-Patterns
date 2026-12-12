# task-scheduler

Least intervals to run tasks with a cooldown. The busiest task drives the schedule: build (maxFreq-1) frames of size (cooldown+1) and add the tasks tied for the maximum, then take the max of that and the raw task count (when there are enough distinct tasks to fill every gap).

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.greedy.tasks.TaskScheduler
```
