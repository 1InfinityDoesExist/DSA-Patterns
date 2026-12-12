# Dynamic Programming — Runnable Java Examples

Plain-Java algorithm demos for the Dynamic Programming pattern. Each module is a self-contained
Maven module with a `main()` that runs the algorithm on example inputs and prints a step-by-step
trace plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21,
groupId `com.codivora.education`) but the modules are plain Java — no Spring web, no server.

DP is not magic — it is four questions. What is the STATE (what does `dp[i]` mean, said in one
English sentence)? What is the RECURRENCE (how does a state build from smaller ones — usually by
asking "what was the last decision?")? What are the BASE CASES? And what ORDER fills the table?
DP applies when a problem has overlapping subproblems (the same question asked twice) and optimal
substructure (big-best built from small-bests); it computes each subproblem once, turning
exponential recursion into polynomial time. Complexity is always states x work-per-state, and if a
state reads only a small window of earlier states, a rolling array collapses the space.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `fibonacci` | one recurrence four ways: naive, memo, table, two vars | O(n) | O(1) |
| `climbing-stairs` | ways to top, dp[i]=dp[i-1]+dp[i-2] (LC 70) | O(n) | O(1) |
| `house-robber` | 1-D take/skip, dp[i]=max(dp[i-1], dp[i-2]+a[i]) (LC 198) | O(n) | O(1) |
| `coin-change` | dp[amt]=1+min(dp[amt-coin]) + greedy counterexample (LC 322) | O(amt·coins) | O(amt) |
| `knapsack-01` | dp[i][cap] take-or-skip, 1-D direction rule, back-trace | O(n·W) | O(W) |
| `longest-increasing-subsequence` | O(n²) DP and O(n log n) patience (LC 300) | O(n log n) | O(n) |
| `longest-common-subsequence` | 2-D string grid, match=diag, recover subsequence (LC 1143) | O(m·n) | O(n) |
| `edit-distance` | 1+min(delete, insert, replace) (LC 72) | O(m·n) | O(n) |
| `unique-paths` | grid dp[r][c]=up+left, obstacles variant (LC 62/63) | O(rows·cols) | O(cols) |
| `word-break` | dp[i] segmentable, backward scan (LC 139) | O(n²·L) | O(n) |
| `partition-equal-subset` | subset-sum knapsack, backward capacity loop (LC 416) | O(n·sum) | O(sum) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp knapsack-01/target/classes com.codivora.education.dp.knapsack.Knapsack01
```

## PDF techniques covered

The four-question framework (state, recurrence, base cases, order) and the same recurrence shown
top-down (memoization = recursion + cache), bottom-up (tabulation), and space-optimized (rolling
variables/rows); the overlapping-subproblems insight seen on Fibonacci's call tree collapsing from
O(2ⁿ) to O(n); the 1-D take/skip family (climbing stairs, house robber); the knapsack family and
its disguises (coin change, partition-equal-subset) with the pseudo-polynomial O(n·W) note and the
1-D backward-vs-forward direction rule (0/1 vs unbounded); the 2-D grid family (unique paths, with
the obstacle variant) and the two-sequence grid (LCS with solution recovery, edit distance as the
three-decision sibling); LIS both O(n²) and O(n log n) patience; word break as a backward-scanning
1-D DP; and the where-greedy-fails contrast on coin change {1,3,4}.
