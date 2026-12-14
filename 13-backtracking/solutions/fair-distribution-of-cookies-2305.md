# 2305 Fair Distribution of Cookies

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

You are given the number of cookies in each bag and the number of children. Every bag goes to exactly one child and no bag is split. The unfairness of a distribution is the largest total any child receives. Return the smallest unfairness over all distributions. There are between 2 and 8 bags and between 2 and 8 children.

![Diagram: Fair distribution of cookies](../diagrams/combination-sum-ii-solution-2305.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the bags largest first"] --> B
 B["One bag at a time"] --> C
 C["Try a child"] --> D
 D["Skip an equal load"] --> E
 E["Undo and continue"] --> F
 F["Smallest largest total"]
```

</details>

## Approach

Sort the bags largest first and place them one at a time. The state is the current total of every child. For each bag, try every child, and skip a child whose total equals the total of the child just tried, because those two children are interchangeable from that point on. Keep the best answer found so far and prune a child whose total plus the bag already reaches it.

```java
import java.util.Arrays;

/** Exact judge adapter for LeetCode 2305. */
class Solution {
    public int distributeCookies(int[] cookies, int k) {
        int[] bags = cookies.clone();
        Arrays.sort(bags);
        for (int i = 0, j = bags.length - 1; i < j; i++, j--) {
            int swap = bags[i];
            bags[i] = bags[j];
            bags[j] = swap;
        }
        return walk(bags, 0, new int[k], Integer.MAX_VALUE);
    }

    private int walk(int[] bags, int index, int[] loads, int best) {
        if (index == bags.length) {
            int worst = 0;
            for (int load : loads) {
                worst = Math.max(worst, load);
            }
            return Math.min(best, worst);
        }
        for (int child = 0; child < loads.length; child++) {
            if (child > 0 && loads[child] == loads[child - 1]) {
                continue;
            }
            if (loads[child] + bags[index] >= best) {
                continue;
            }
            loads[child] += bags[index];
            best = walk(bags, index + 1, loads, best);
            loads[child] -= bags[index];
            if (loads[child] == 0) {
                break;
            }
        }
        return best;
    }
}
```

## Why it is correct

Every distribution is a path of the search, because the search tries every child for every bag in turn, so the best answer over the paths is the best distribution. The skip removes only paths that are copies of another path: two children with the same total can be exchanged in the rest of the assignment without changing any total, so the path through the second one gives the same unfairness as the path through the first. The prune removes only paths that cannot beat the best answer already found, because totals never decrease as bags are added.

## Cost

The search tries at most the number of children to the power of the number of bags paths, and the skip and the prune cut that down. The lesson limits are small enough that this is quick, and the tests compare the result against a search that tries every path with no skip, on 150 random cases.

## Edges

One bag and one child gives that bag's count. Equal bag counts are where the skip earns its place, and the second official example has three bags of 2. A bag larger than the best total found so far is pruned, which is why the largest bag is placed first.

## What is checked

The tests run both official examples, a single bag, and 150 random cases against an oracle that tries every assignment of the bags. The oracle is exponential, so it runs only on small inputs. No online judge verdict is claimed.
