# Solution: Maximum Number of Achievable Transfer Requests (1601)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1601](../diagrams/generate-subsets-solution-1601.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Net change for each building"] --> B
 B["A call looks at one request"] --> C
 C["Exclude it: call for the next"] --> D
 D["Include it: move one, call, move back"] --> E
 E["At the end: every net change is 0"]
```

</details>

## Problem and contract

[Problem 1601](https://leetcode.com/problems/maximum-number-of-achievable-transfer-requests/) has `n` buildings and a list of requests `[from, to]`, each one an employee who wants to move from one building to another. A list of requests is achievable when every building has a net change of zero. Return the maximum number of achievable requests. Official examples: `n = 5` with `[[0,1],[1,0],[0,1],[1,2],[2,0],[3,4]]` gives 5, `n = 3` with `[[0,0],[1,2],[2,1]]` gives 3, and `n = 4` with `[[0,3],[3,1],[1,2],[2,0]]` gives 4. Official constraints: `1 <= n <= 20`, `1 <= requests.length <= 16`, and `0 <= from, to < n`.

## Approach

The class keeps a net count for each building. A call looks at one request. Excluding it is the call for the next request. Including it takes one from the net count of the first building and adds one to the second, calls for the next request, and then moves them back. At the end of the requests the choice is achievable only if every net count is zero, and then it counts the requests included. A call returns the most included requests, or -1 when no choice from there is achievable, and the answer is the top result or 0. A request that stays in one building changes nothing, so it can always be included. There is no refusal test here, because a partial choice may balance later, so every call is made.

## Native code

```java
/** Standalone solution: one call looks at one request and either excludes it or includes it, which moves one employee out of a building and into another, and the call undoes that move before it returns. At the end of the requests the included ones are achievable when every building is back at zero net change. The call returns the most included requests, or -1 when none of the choices from there is achievable. */
public final class TransferRequests {
    public int maxRequests(int n, int[][] requests) {
        return Math.max(0, best(requests, new int[n], 0));
    }

    private int best(int[][] requests, int[] net, int index) {
        if (index == requests.length) {
            for (int v : net) if (v != 0) return -1;
            return 0;
        }
        int skip = best(requests, net, index + 1);
        net[requests[index][0]]--;
        net[requests[index][1]]++;
        int take = best(requests, net, index + 1);
        net[requests[index][0]]++;
        net[requests[index][1]]--;
        return Math.max(skip, take < 0 ? -1 : take + 1);
    }
}
```

## Complexity

Time O(2^r times n) for `r` requests and `n` buildings, which is 131071 calls and a check of 20 counts at each of the 65536 ends for the largest input. Space O(n + r) for the counts and the calls.

## What was tested

The official examples above, a single request between two buildings, a ring of 16 requests, and 300 random cases of up to 16 requests and 20 buildings against a loop over masks of requests, in the module tests, plus 10000 random cases from a separate harness (seed 1049). The mask loop shares the idea of choosing a subset of requests with the solution, but it is a different method from the recursion.

## Mistakes to avoid

- Forgetting to move the employee back before the next call.
- Checking only the buildings of the included requests and not all of them.
- Using a refusal test on a partial choice, which may still balance later.
- Returning the number of requests and not the number achievable.
