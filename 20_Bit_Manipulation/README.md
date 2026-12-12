# Bit Manipulation — Runnable Java Examples

Plain-Java algorithm demos for the Bit Manipulation pattern. Each module is a self-contained Maven
module with a `main()` that runs the algorithm on example inputs and prints a step-by-step trace
plus edge cases.

Built under the Spring Boot Maven umbrella (`spring-boot-starter-parent 3.5.16`, Java 21, groupId
`com.codivora.education`) but the modules are plain Java — no Spring web, no server.

Bit manipulation works on integers one bit at a time (AND, OR, XOR, shifts) and gives constant-time,
zero-allocation answers where others reach for a HashSet. The toolkit is about ten identities: XOR
cancels pairs (x^x=0), so it finds a lone element in O(1) space; `n & (n-1)` erases the lowest set
bit, powering both bit-counting (Kernighan) and the power-of-two check; `x & -x` isolates the lowest
set bit (thanks to two's complement, -x = ~x + 1); an int is a set of 32 flags with the
check/set/clear/toggle quartet; and the numbers 0..2ⁿ−1 each encode a subset for bitmask enumeration
and bitmask DP. The one habit that avoids bugs: know Java's arithmetic `>>` (sign-preserving) versus
logical `>>>` (zero-fill), and say "two's complement" when negatives are involved.

## Modules

| Module | Technique | Time | Space |
| --- | --- | --- | --- |
| `bit-operations` | check/set/clear/toggle bit i, x & 1 odd test | O(1) | O(1) |
| `count-set-bits` | Kernighan n&(n-1), Counting Bits DP (LC 191/338) | O(popcount) | O(1) |
| `single-number` | XOR fold; Missing Number; triples mod-3 (LC 136/268/137) | O(n) | O(1) |
| `two-single-numbers` | XOR then split on diff & -diff (LC 260) | O(n) | O(1) |
| `power-of-two` | n>0 && (n&(n-1))==0, the x>0 guard (LC 231) | O(1) | O(1) |
| `subsets-bitmask` | numbers 0..2ⁿ-1 as subsets, power set (LC 78) | O(n·2ⁿ) | O(n·2ⁿ) |
| `lowest-set-bit` | x & -x isolate vs x & (x-1) clear | O(1) | O(1) |
| `twos-complement` | -x=~x+1, >> vs >>>, sign-extension traps | O(1) | O(1) |

## Build

```bash
mvn -q -o compile
```

## Run a demo

```bash
java -cp single-number/target/classes com.codivora.education.bits.single.SingleNumber
```

## PDF techniques covered

The XOR-cancels-pairs family (Single Number folded on [4,1,2,1,2], Missing Number by XOR-ing indices
with values, single-among-triples by per-bit mod-3, and two single numbers split by the lowest
differing bit `diff & -diff`); the `n & (n-1)` lowest-bit eraser behind Kernighan's O(popcount)
bit count and the Counting Bits DP `dp[i]=dp[i&(i-1)]+1`; the power-of-two check with its essential
`x>0` guard; the check/set/clear/toggle mask quartet and the `x & 1` odd test; bitmask subsets where
each integer 0..2ⁿ−1 is a subset (the recursion-free power set and the seed of bitmask DP);
`x & -x` isolating the lowest set bit; and two's complement (`-x = ~x + 1`) with the arithmetic-vs-
logical shift distinction, the sign-extension widening trap (`byte -1 & 0xFF`), `Integer.MIN_VALUE`
having no positive twin, and shift counts wrapping mod 32.
