[Stack](../README.md) | [Repository root](../../README.md)

# 1006 Clumsy Factorial

## What the problem asks

A clumsy factorial replaces the multiplications of a factorial with a cycle: multiply by the next number, divide by the next, add the next, subtract the next, then repeat from multiply. The answer is the value of that expression for n. The official statement is at https://leetcode.com/problems/clumsy-factorial/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The operations are in a fixed order, so the tight ones always apply to the number just read and the loose ones always apply to the total. That means one running term and one running total are enough.

</details>

<details>
<summary>Hint two</summary>

A plus or a minus closes the current term: add it to the total with the pending sign, then start a new term with the next number and the new sign.

</details>

<details>
<summary>Hint three</summary>

Walk the numbers from n down to one, keep the cycle position, and remember that the term is closed once more after the last number is read.

</details>

## The solution

One pass down the numbers, one term and one total.

```java
    public static int clumsy(int n) {
        String ops = "*/+-";
        int total = 0;
        int term = n;
        int sign = 1;
        int phase = 0;
        for (int i = n - 1; i >= 1; i--) {
            char op = ops.charAt(phase);
            if (op == '*') {
                term *= i;
            } else if (op == '/') {
                term /= i;
            } else {
                total += sign * term;
                sign = op == '+' ? 1 : -1;
                term = i;
            }
            phase = (phase + 1) % 4;
        }
        total += sign * term;
        return total;
    }
```

The cycle index advances by one per number read, so the operation applied to a number is decided by its distance from n.

## Complexity

One step per number, so the time is n and the space is constant.

## Where it goes wrong

- Applying the operations in the wrong order, which changes the answer for every n above three.
- Dividing before multiplying in the cycle, which is a different expression.
- Forgetting to add the last term to the total after the loop.
- Keeping the sign of the term separate from the sign of the total, which double counts a minus.
- Starting the cycle at the wrong phase, which shifts every operation by one.

![Diagram: The cycle of four operations](../diagrams/pf-solution-1006.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Multiply, then divide"]
 A --> B["Then plus, then minus"]
 B --> C["Repeat the cycle"]
```

</details>

