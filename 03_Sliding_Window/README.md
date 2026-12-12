# Sliding Window Pattern — Runnable Java Examples

Plain-Java algorithm demos for the Sliding Window pattern. Each module has a `main()` that
runs the algorithm on example inputs and prints a step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`); the modules are plain Java — no Spring web.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `fixed-window-max-sum` | Fixed size k, add-one drop-one (LC 643) | O(n) | O(1) |
| `longest-substring-no-repeat` | Variable window + last-seen map (LC 3) | O(n) | O(min(n, alphabet)) |
| `min-window-substring` | need/have counters, inverted rhythm (LC 76) | O(n) | O(alphabet) |
| `longest-repeating-char-replacement` | maxFreq window (LC 424) | O(n) | O(1) |
| `at-most-k-distinct` | Variable window + frequency map (LC 340) | O(n) | O(k) |
| `subarray-count-atmost` | atMost(K) − atMost(K−1) counting (LC 713, 992) | O(n) | O(k) |
| `monotonic-deque-window-max` | Maximum of every window (LC 239) | O(n) | O(k) |
| `min-size-subarray-sum` | Shrink-is-a-while, positive values (LC 209) | O(n) | O(1) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp monotonic-deque-window-max/target/classes \
  com.codivora.education.slidingwindow.dequemax.MonotonicDequeWindowMax
```

## PDF techniques covered

Fixed vs variable windows, longest-substring-without-repeats, the while-not-if shrink rule,
at-most-K-distinct with a frequency map, minimum window substring (need/have), the monotonic
deque for window maxima, longest repeating character replacement (maxFreq), the
atMost(K)−atMost(K−1) counting trick, and the caveat that negatives break window monotonicity.
