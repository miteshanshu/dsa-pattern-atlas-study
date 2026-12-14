# Solution: Product of the Last K Numbers (1352)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1352: design an algorithm that accepts a stream of integers and retrieves the product of the last `k` integers of the stream. Implement the class `ProductOfNumbers` with a constructor, a method `add(int num)` that appends `num` to the stream, and a method `getProduct(int k)` that returns the product of the last `k` numbers in the current list, where the current list always has at least `k` numbers. The test cases are generated so that the product of any contiguous sequence fits in a 32-bit integer. Official limits: `0 <= num <= 100`, `1 <= k <= 4 * 10^4`, at most `4 * 10^4` calls, and the follow-up asks for O(1) `getProduct` and `add`.

![Diagram: Solution: Product of the Last K Numbers (1352)](../diagrams/product-self-solution-1352.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep prefix products in a list"] --> B
 B["A zero clears the list"] --> C
 C["Last k is one division"] --> D
 D["Too far back: the answer is 0"]
```

</details>

[Editable diagram](../diagrams/product-self-solution-1352.mmd).

## Approach

Keep a list of prefix products since the last zero, starting with the single cell 1. A value that is not 0 appends the last cell times the value. A 0 clears the list back to the single cell 1, because a product that spans a zero cannot be rebuilt by division. For a query `k`, let `s` be the list size. If `k >= s`, the last `k` values reach the zero or beyond it, so the answer is 0. Otherwise the answer is the last cell divided by the cell `k` places before it. The division is exact. The [proof page](../explanations/product-self-proof.md) states why.

## Native code

```java
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: prefix products since the last zero, so the product of the last k is one division. */
public final class ProductOfNumbers {
    private final List<Integer> prefix = new ArrayList<>();

    public ProductOfNumbers() {
        prefix.add(1);
    }

    public void add(int num) {
        if (num == 0) {
            prefix.clear();
            prefix.add(1);
        } else {
            prefix.add(prefix.get(prefix.size() - 1) * num);
        }
    }

    public int getProduct(int k) {
        int size = prefix.size();
        if (k >= size) return 0;
        return prefix.get(size - 1) / prefix.get(size - 1 - k);
    }
}
```

## Complexity

Time O(1) for `add` and for `getProduct`. Space O(n) for the list, which never holds more cells than there are values since the last zero.

## What was tested

The native class returns the official numbers 20, 40, 0 and 32 for the example stream. In `ProductExceptSelfPracticeTest` the class matches a direct product of the last `k` values on 1000 random streams of 14 steps with values from 0 to 3, and 40000 ones give the product 1 for `k = 40000`. A separate harness compares the native class with its own direct product on 30000 random streams of 12 steps (seed 1025) and printed `ok 30000 seed 1025`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Keeping the cells across a zero, so the next cell is 0 and every division fails. Dividing by a zero cell. Using `k > s` instead of `k >= s` for the zero test, which reads a cell before the start of the list. Starting the list with no cell 1, so the first query has nothing to divide by. Forgetting that a 0 in the stream makes every product that reaches it 0.

## A dry run on the stream 3 0 2 5 4

The list starts as `1`.

- Add 3: the list is `1 3`.
- Add 0: the list is cleared to `1`.
- Add 2: the list is `1 2`.
- Add 5: the list is `1 2 10`.
- Add 4: the list is `1 2 10 40`, size 4.

Queries: `k = 2` gives `40 / 2 = 20`, `k = 3` gives `40 / 1 = 40`, and `k = 4` is not below the size 4, so it gives 0. After adding 8 the list is `1 2 10 40 320`, and `k = 2` gives `320 / 10 = 32`.

## Why one division is exact

Each cell is the product of all values since the last zero up to that point. The last cell divided by the cell `k` places before it leaves exactly the product of the last `k` values, and each divisor is a factor of the dividend. No cell is 0, because the list restarts at a zero, so the division is always defined.
