# A floor root and a perfect square ask different questions

[Searching note](../06-searching-algorithms/notes/14-square-root-of-number.md) | [Repository](../README.md)

![Diagram: A floor boundary is not equality](diagrams/integer-root-floor-vs-square.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Input 10\nCandidates 1, 2, 3 are feasible"]
 B["Floor root is 3\n10 / 3 equals 3"]
 C["But remainder is 1\n3 times 3 is 9, not 10"]
 D["Perfect-square test needs equality\nCeiling root is 4"]
 A --> B
 B --> C
 C --> D
```

</details>

For 10, the floor root is 3, the ceiling root is 4 and exact-square membership is false. A method can answer one correctly and still be wrong for the others. I write the result contract before choosing an equality test.

## Choose by the output contract

|Question|Result for 10|Test or transform|Cost after floor|
| --- | --- | --- | --- |
|Largest r with `r*r`<=n|3|Keep last feasible candidate|None|
|Is n an exact square?|false|r==0, or n/r==r and n%r==0|O(1)|
|Smallest r with `r*r`>=n|4|Exact floor unchanged; otherwise r+1|O(1)|
|Approximate real square root|About 3.162|Needs an error/precision contract|Different algorithm contract|

The generic API rejects negative input and treats 0 as a square. Official 367 supplies positive ints only. That narrower judge input is preserved in the standalone file rather than silently changing the generic API.

## Division comparison versus multiplication

For a positive candidate, middle<=n/middle is an exact feasibility test. However, middle==n/middle does not test exact-square membership, because the quotient discards a remainder. Check the remainder too. At 0, avoid division and return the known result.

Multiplication is fine if its operands' range proves the product fits. In the 367 and 633 standalone programs the candidate is at most Integer.MAX_VALUE and is held as long. Its square is below 2^62 and fits signed long. That proof does not transfer to a long-domain candidate range. The generic floor method therefore uses division. Widening after int multiplication does not help.

## Repeated root search versus a pair frontier

For 633, choose a from 0 through floor(sqrt(c)). The residual `c-a*a` must be a square. Searching that residual gives O(sqrt(c) log(c+1)+1) time and O(1) space. It directly applies this lesson's pattern and includes 0 as a possible second component.

A faster alternative starts a=0 and b=floor(sqrt(c)). Compare `a*a`+`b*b` with c. If too small, all remaining smaller b values at that a are also too small, so raise a. If too large, all remaining larger a values at that b are also too large, so lower b. Stop at equality or when a>b. There are O(sqrt(c)+1) frontier steps and constant space. The implementation restricts c to nonnegative int, so both squared components and their sum fit long. Do not extend it to arbitrary long c without a new sum-overflow argument.

Both methods are included in the library. The standalone 633 solution deliberately uses residual binary search to practise the required mapping. The comparison does not claim that restarting binary search is the fastest method for 633.

## Library root versus floating approximation

Java 17 BigInteger.sqrt returns an exact integer floor and rejects negative values. It is a useful independent test oracle. It would bypass the interview exercise if used as the submitted implementation. Math.sqrt instead returns the nearest representable double root of its double argument. It does not promise that casting the result gives the original long's exact floor after rounding the input.

Integer Newton iteration is another option. Its arithmetic can overflow if an average is formed carelessly, and integer iteration can alternate near a nonsquare boundary. It needs its own termination condition. No Newton program is presented here as though it follows automatically from this binary-search proof.

## What I would choose

For a primitive exact floor over the whole nonnegative long domain, use division-based answer search. For an int-only exact-square judge, a long product has a short valid proof. For repeated two-square sums, use the pair frontier when speed matters, or residual search to practise this pattern. For arbitrary-precision production arithmetic without an implementation exercise, use the supported integer library API and account for bit cost.

[Worked trace](../worked-examples/integer-root-27-probes.md) | [Practice](../problem-sets/integer-root-boundary.md) | Sources and caveats
