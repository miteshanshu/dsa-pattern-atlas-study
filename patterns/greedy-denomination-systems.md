[Patterns](../README.md) | [Repository root](../README.md)

# Greedy on suitable denomination systems

![Diagram: take the largest coin that fits](diagrams/greedy-denomination-systems.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A system of coins and one amount] --> B[Sort the coins and take the largest that fits]
  B[Sort the coins and take the largest that fits] --> C[Repeat on what is left]
  C[Repeat on what is left] --> D[Exact only where a larger coin never loses to smaller ones]
  D[Exact only where a larger coin never loses to smaller ones] --> E[Check the system before trusting the walk]
```

</details>

## Central idea and why it works

Taking the largest coin that fits is the first reading anyone writes for making change, and on the systems money uses it is also the right one: 63 with 1, 5, 10 and 25 takes six coins and no combination takes fewer. The reading is one loop per coin taken and needs no table at all.

It is exact when a larger coin can always stand in for the smaller coins it replaces. A sufficient condition is that every coin is at least twice the next smaller coin, because then two of the smaller are still no more than the larger, so spending the larger never costs an extra coin. The systems 1, 5, 10 and 25 and 1, 2, 5, 10 and 20 both have the property.

Without the property the walk can lose, and the smallest system where it does is 1, 3 and 4: for 6 the walk takes 4 and then two coins for the 2 that is left, while 3 and 3 takes two.

## Complexity and when to choose it

One sort and one loop per coin taken, so the coins once for the sort and the number of coins taken after it, with no extra space beyond the sorted copy. Choose it where the system is known to suit it, which for money is every real system in use; check the system rather than assuming it, and keep the table as the answer where the check fails.

## Template implementation

```java
    /** Takes the largest coin that fits until the amount is gone, which is exact only on some systems. */
    public static int greedy(int[] coins, int amount) {
        int[] sorted = Arrays.copyOf(coins, coins.length);
        Arrays.sort(sorted);
        int left = amount;
        int taken = 0;
        for (int at = sorted.length - 1; at >= 0 && left > 0; at--) {
            while (left >= sorted[at]) {
                left -= sorted[at];
                taken++;
            }
        }
        return left == 0 ? taken : -1;
    }
```

## Pitfalls

- Trusting the walk on a system nobody checked. The counterexample is small enough to test in one line: 1, 3 and 4 for 6.
- Sorting inside the loop rather than once, which turns the cost into the coins taken times the sort.
- Returning zero for an amount that cannot be made, which reads like a success. The template returns minus one instead.
- Forgetting that the walk never revisits a choice, so a wrong large coin is never taken back.

## Where to read next

- [The table when greedy fails](dp-when-greedy-fails.md)
- [Minimum Coins](../21-greedy-algorithms/notes/12-minimum-coins.md)
- [1217 Minimum Cost to Move Chips](../21-greedy-algorithms/solutions/minimum-cost-to-move-chips-to-the-same-position-1217.md)
