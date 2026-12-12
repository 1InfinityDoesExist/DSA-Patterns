# course-schedule

Course Schedule I and II (LC 207 / 210) are topological sort in disguise. Model each course as
a node and each prerequisite as a directed edge, then run Kahn's algorithm: peel in-degree-0
courses onto the order. If you finish having placed all V courses, that order is a valid study
plan; if fewer, the leftovers wait on each other in a cycle and the schedule is impossible.
Same loop answers both "can you finish?" and "give me an order".

- Time: O(V+E)
- Space: O(V)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.graphs.courseschedule.CourseSchedule
```
