# Greedy — Runnable Java Examples

Plain-Java algorithm demos for the Greedy pattern. Each module is a self-contained Maven module
with a `main()` that runs the algorithm on example inputs and prints a step-by-step trace plus
edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21, groupId
`com.codivora.education`) but the modules are plain Java — no Spring web, no server.

A greedy algorithm makes the locally best choice at each step and never looks back. The code is
always easy — usually a sort and one smart pass — so the real skill is knowing WHEN greed is safe
and being able to say why. Greedy is correct only when the problem has the greedy-choice property
(a local best that belongs to some global optimum) and optimal substructure. Experts justify it
with the exchange argument: swap any optimal solution's choice for the greedy choice without making
it worse, repeat, and the optimal morphs into the greedy answer. Before trusting a greedy, hunt for
a small counterexample — if choices interact (like 0/1 knapsack), no sort order captures it and the
problem is really DP.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `interval-scheduling` | max non-overlapping, sort by END + start-time trap | O(n log n) | O(1) |
| `merge-intervals` | sort by START, sweep and fuse overlaps (LC 56) | O(n log n) | O(n) |
| `jump-game` | farthest-reach one pass; Jump Game II min jumps (LC 55/45) | O(n) | O(1) |
| `gas-station` | feasibility total + restart after worst failure (LC 134) | O(n) | O(1) |
| `task-scheduler` | frame from the busiest task + cooldown gaps (LC 621) | O(n) | O(1) |
| `fractional-knapsack` | ratio-greedy, provably optimal when divisible | O(n log n) | O(n) |
| `exchange-argument` | greedy vs brute force; 0/1 knapsack 160 vs 220 fail | O(n log n) / O(2ⁿ) | O(n) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp exchange-argument/target/classes com.codivora.education.greedy.proof.ExchangeArgument
```

## PDF techniques covered

The greedy-choice property and optimal substructure as the two conditions greedy needs, and the
exchange-argument / greedy-stays-ahead proof techniques (demonstrated empirically by matching
greedy against brute-force optimal); interval scheduling by earliest END time with the sort-by-START
counterexample; interval merging by START time; the expanding-reach trick for Jump Game and the
BFS-flavored layer counting for Jump Game II; gas station's feasibility-total plus restart-after-
failure rule; task scheduler's busiest-task frame with cooldown; fractional knapsack where the same
ratio-greedy IS optimal because items are divisible; and the two where-greedy-fails contrasts —
coin change {1,3,4} and 0/1 knapsack by ratio (greedy 160 vs optimal 220) — with the decision test
for choosing greedy over DP.
