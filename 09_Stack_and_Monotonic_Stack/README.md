# Stack & Monotonic Stack — Runnable Java Examples

Plain-Java algorithm demos for the Stack & Monotonic Stack pattern. Each module is a
self-contained Maven module with a `main()` that runs the algorithm on example inputs and
prints a step-by-step trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`,
Java 21, groupId `com.codivora.education`) but the modules are plain Java — no Spring
web, no server.

Two superpowers: the plain stack matches anything that nests (LIFO); the monotonic stack
answers the whole next/previous greater/smaller family in O(n) — "pop the beaten; you are
their answer".

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `valid-parentheses` | Push openers, pop-match closers, LC 20 | O(n) | O(n) |
| `min-stack` | O(1) getMin via min-so-far stack, LC 155 | O(1) ops | O(n) |
| `evaluate-rpn` | Postfix evaluation, LC 150 | O(n) | O(n) |
| `next-greater-element` | Monotonic decreasing index stack | O(n) | O(n) |
| `daily-temperatures` | Next-greater as a distance, LC 739 | O(n) | O(n) |
| `largest-rectangle` | Increasing stack, pop reveals rectangle, LC 84 | O(n) | O(n) |
| `trapping-rain-water` | Pop closes basins between walls, LC 42 | O(n) | O(n) |
| `decode-string` | Two stacks for nested repeats, LC 394 | O(n) | O(n) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp largest-rectangle/target/classes \
  com.codivora.education.stack.histogram.LargestRectangle
```

## PDF techniques covered

Valid parentheses (LIFO is the nesting rule, three fail modes), min-stack with an
auxiliary min-so-far snapshot stack, RPN/postfix evaluation, the monotonic-stack
next-greater engine and its O(n) push-once/pop-once argument, daily temperatures as
next-greater with a distance answer (store indices), largest rectangle in a histogram
(the boss level: each pop reveals height x ruled width, sentinel flush), trapping rain
water via the stack basin method, and decode-string with a count stack plus a segment
stack for nested repeats.
