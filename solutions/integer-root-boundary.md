# Integer-root practice solutions

[Practice set](../problem-sets/integer-root-boundary.md) | [Searching note](../06-searching-algorithms/notes/14-square-root-of-number.md) | [Repository](../README.md)

![Diagram: Search the residual, not the original number](diagrams/integer-root-residual-five.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["c = 5, choose a = 0\nResidual 5 is not a square"]
 B["Choose a = 1\nResidual is 5 minus 1 = 4"]
 C["Binary search finds b = 2\n2 times 2 equals 4"]
 D["Return true\n1 times 1 plus 2 times 2 equals 5"]
 A --> B
 B --> C
 C --> D
```

</details>

These are original programs using the verified official Java signatures. Each file is a separate default-package Solution. Do not compile the three together as one package. The statement domain is narrower than the generic nonnegative-long teaching library.

## 69, keep the last feasible candidate

Start the closed range at 1 and high=x. For 0 it is empty and the saved answer 0 is correct. Every evaluated midpoint is positive. Passing middle<=x/middle saves a feasible candidate and moves right. Failure moves left. Every update discards the midpoint. The answer is the greatest feasible root after the interval empties. For 8, 4 fails,2 passes and 3 fails, returning 2.

Time O(log(x+1)), auxiliary space O(1). The original int input is never multiplied. The exact standalone file is [sqrt 69](../06-searching-algorithms/judge/sqrt-69/Solution.java).

```java
class Solution {
    public int mySqrt(int x) {
        long low = 1, high = x, answer = 0;
        while (low <= high) {
            long middle = low + (high - low) / 2;
            if (middle <= x / middle) {
                answer = middle;
                low = middle + 1;
            } else high = middle - 1;
        }
        return (int) answer;
    }
}
```

## 367, compare exact widened squares

The official input is positive int. A midpoint is a long in 1..num, so `middle*middle` is at most (2^31-1)^2, below 2^62 and safely inside signed long. Equality returns true. If the square is too small, all smaller candidates fail exact equality too; if too large, all larger candidates fail. An empty range returns false.

Time O(log(num+1)), auxiliary space O(1). This product form is not claimed safe for an arbitrary long-domain upper endpoint. The exact file is [perfect-square 367](../06-searching-algorithms/judge/perfect-square-367/Solution.java).

```java
class Solution {
    public boolean isPerfectSquare(int num) {
        long low = 1, high = num;
        while (low <= high) {
            long middle = low + (high - low) / 2;
            long square = middle * middle;
            if (square == num) return true;
            if (square < num) low = middle + 1;
            else high = middle - 1;
        }
        return false;
    }
}
```

## 633, fix one component and search the residual

For any representation `a*a`+`b*b`=c, a nonnegative representative a lies between 0 and floor(sqrt(c)). Enumerating those a values cannot miss a solution. For each a, the remaining task is `b*b`=`c-a*a`. Binary-search exact long squares over [0,residual]. Unlike a division predicate, this product test may safely include 0. All operands are bounded by an int-sized residual, so products fit long.

For 5, a 0 leaves 5 and no exact square. a 1 leaves 4, whose root 2 is found. For 3, the residuals 3 and 2 fail and the loop returns false. For 0, a 0 and b 0 return true. The loop's final `a*a` check also fits long because a never exceeds 46341 on this int domain.

The outer loop has O(sqrt(c)+1) candidates. Each inner search takes O(log(c+1)+1), giving O((sqrt(c)+1)(log(c+1)+1)) time, usually written O(sqrt(c) log(c+1)+1), and O(1) auxiliary space. The two-pointer alternative in the [library](../06-searching-algorithms/src/main/java/atlas/searching/IntegerSquareRoot.java) reduces this to O(sqrt(c)+1). The exact residual-search file is [square-sum 633](../06-searching-algorithms/judge/square-sum-633/Solution.java).

```java
class Solution {
    public boolean judgeSquareSum(int c) {
        for (long a = 0; a * a <= c; a++) {
            long remainder = c - a * a;
            long low = 0, high = remainder;
            while (low <= high) {
                long middle = low + (high - low) / 2;
                long square = middle * middle;
                if (square == remainder) return true;
                if (square < remainder) low = middle + 1;
                else high = middle - 1;
            }
        }
        return false;
    }
}
```

## Why the checks are independent

The JUnit tests use Java 17 BigInteger.sqrt and exact BigInteger products for full-long boundary certificates. They separately enumerate small square-sum pairs. Trace checks recompute every interval and branch. Standalone files are compiled separately against each official signature and tested without importing the teaching library. A passing library test cannot hide a transcription mistake in a judge fence.

[Pattern proof](../patterns/searching-integer-root-boundary.md) | [Worked trace](../worked-examples/integer-root-27-probes.md) | Source ledger
