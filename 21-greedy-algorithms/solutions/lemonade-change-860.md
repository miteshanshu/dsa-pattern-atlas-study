[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 860. Lemonade Change

## The statement

Every customer in the queue buys one lemonade for five dollars and pays with a five, a ten or a twenty. Give each the right change from the bills already taken, starting with nothing in hand, and return whether every customer can be served.

## Hints

1. Only the bills in the till matter, and only three kinds of them, so three counts are the whole state.
2. A ten can only be changed by a five, so a ten is never worth keeping while a five is needed.
3. At a twenty, hand back a ten and a five when both are there, and three fives only when no ten is left.

## The solution

```java
package atlas.greedy;

/** LeetCode 860. Lemonade Change. */
public final class Q860 {

    private Q860() {
    }

    /**
     * Returns whether every customer in the queue can be given the right change, where each pays with
     * a five, a ten or a twenty and nothing is in hand at the start.
     *
     * <p>The reading is the row's: the local choice at every twenty is to give back a ten and a five
     * when a ten is in hand, because a five is the only bill that can change a ten and a ten is worth
     * nothing to any later customer. Only when no ten is left does the reading give back three fives.</p>
     */
    public static boolean lemonadeChange(int[] bills) {
        int fives = 0;
        int tens = 0;
        for (int bill : bills) {
            if (bill == 5) {
                fives++;
            } else if (bill == 10) {
                if (fives == 0) {
                    return false;
                }
                fives--;
                tens++;
            } else {
                if (tens > 0 && fives > 0) {
                    tens--;
                    fives--;
                } else if (fives >= 3) {
                    fives -= 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
```

## What it costs

One pass over the bills and three counters, so the work is the customers and the space is three numbers. There is no search and no sorting, because the state is small enough that the local choice is the whole reading.

## On the official examples

- The bills 5, 5, 5, 10, 20 can all be served.
- The bills 5, 5, 10, 10, 20 cannot, because the last customer needs a ten and a five and only tens are left.

## Why the ten goes back first

A ten is only useful to change a twenty, and a five is useful to change both a ten and a twenty. Giving back a ten and a five therefore keeps the more flexible bill, which is the exchange argument in one line: any answer that gives back three fives while a ten is held can be swapped for the ten and a five without losing the ability to serve the rest.

![Diagram: three counts and the choice at a twenty](../diagrams/gfd-solution-860.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A five is counted] --> B[A ten needs a five back]
  B[A ten needs a five back] --> C[A twenty gives ten and five first]
  C[A twenty gives ten and five first] --> D[Three fives only when no ten is left]
```

</details>

## Where to read next

- [Local Optimal Choice](../../patterns/local-optimal-choice.md)
- [Two City Scheduling](two-city-scheduling-1029.md)
- [The row that teaches the reading](../notes/01-greedy-fundamentals.md)
