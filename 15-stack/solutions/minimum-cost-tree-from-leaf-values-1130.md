[Stack](../README.md) | [Repository root](../../README.md)

# 1130 Minimum Cost Tree From Leaf Values

## What the problem asks

An array of leaf values in order, and the answer is the smallest possible sum of the internal node values over every binary tree whose leaves are that array. Each internal node is the product of the largest leaf in its left part and the largest leaf in its right part. The official statement is at https://leetcode.com/problems/minimum-cost-tree-from-leaf-values/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A leaf that is not the largest in its neighbourhood must eventually be paired with a larger leaf, and the cheapest partner is the smaller of the nearest greater leaf on each side.

</details>

<details>
<summary>Hint two</summary>

That is a decreasing stack of leaves: an arriving leaf pops every leaf not greater than it, and each popped leaf is charged its value times the smaller of the stack top and the arrival.

</details>

<details>
<summary>Hint three</summary>

Leaves that never meet a greater value are still on the stack at the end, so a sentinel larger than every value lets the same loop close them without a separate case.

</details>

## The solution

The pass keeps a decreasing stack with a sentinel on top, charges every popped leaf against the smaller of its two neighbours, and then closes the stack the same way.

```java
    public static int mctFromLeafValues(int[] arr) {
        Deque<Integer> waiting = new ArrayDeque<>();
        waiting.push(Integer.MAX_VALUE);
        int total = 0;
        for (int value : arr) {
            while (waiting.peek() <= value) {
                int middle = waiting.pop();
                total += middle * Math.min(waiting.peek(), value);
            }
            waiting.push(value);
        }
        while (waiting.size() > 2) {
            int middle = waiting.pop();
            total += middle * waiting.peek();
        }
        return total;
    }
```

The sentinel is the whole trick of the short version: it removes the empty stack check from the pop loop and from the closing loop, and it is why the closing condition is a size above two.

## Complexity

One push and at most one pop per leaf, so the time is the length of the array and the space is the length in the worst case, which is a falling array.

## Where it goes wrong

- Charging a popped leaf against the arrival only, which ignores the greater leaf below it and overcharges.
- Charging it against the stack top only, which ignores the arrival and undercharges.
- Popping with a strict comparison, which leaves equal leaves on the stack and charges them twice.
- Forgetting the closing loop, which drops the leaves that never met a greater value.
- Building the tree instead of the cost, which is more code for the same answer.

![Diagram: A decreasing stack of leaves](../diagrams/pg-solution-1130.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A decreasing stack of leaves"]
 A --> B["The top is the smaller leaf"]
 B --> C["Charge it against the smaller side"]
 C --> D["A sentinel closes the rest"]
```

</details>

