[Linked List](../README.md) | [Repository root](../../README.md)

# 1052 Grumpy Bookstore Owner

## What the problem asks

The store is open for a given number of minutes. Each minute brings some customers, and in some minutes the owner is grumpy, so those customers leave unsatisfied. The owner can stay calm for one stretch of a given length. Return the largest number of satisfied customers over the whole day.

The official statement is at https://leetcode.com/problems/grumpy-bookstore-owner/ and the method name maxSatisfied is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Separate the day into two parts. Some minutes are calm already, and nothing can take those customers away. The stretch can only buy minutes that are grumpy.

</details>

<details>
<summary>Hint two</summary>

Once the calm minutes are counted, the only question is which stretch of the given length holds the most grumpy customers. That is a window of fixed width sliding once over the day.

</details>

<details>
<summary>Hint three</summary>

Keep the window's gain as it slides: add the minute that enters, subtract the minute that leaves. Remember the best gain seen, and add it to the calm total at the end.

</details>

## The approach

Count the calm customers first, which is one pass and needs no window. Then place the window on the first minutes, sum only the grumpy customers inside it, and slide it one minute at a time, updating the gain by the entering and leaving minutes. The answer is the calm total plus the largest gain.

The window's two ends are exactly the given length apart and move one step at a time, which is the row's gap on an array.

![Diagram: The fixed window of 1052](../diagrams/rn-solution-1052.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Calm minutes always count"]
 A --> B["Window gain on grumpy minutes"]
 B --> C["Slide the window once"]
 C --> D["Calm plus best gain"]
```

</details>

## The code

```java
class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int calm = 0;
        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i] == 0) {
                calm += customers[i];
            }
        }
        int gain = 0;
        for (int i = 0; i < minutes; i++) {
            if (grumpy[i] == 1) {
                gain += customers[i];
            }
        }
        int best = gain;
        for (int end = minutes; end < customers.length; end++) {
            if (grumpy[end] == 1) {
                gain += customers[end];
            }
            if (grumpy[end - minutes] == 1) {
                gain -= customers[end - minutes];
            }
            best = Math.max(best, gain);
        }
        return calm + best;
    }
}
```

## Cost

One pass to count the calm minutes and one pass of the window, so the time is linear in the length and the extra space is constant. The window is placed once per position, which on the official example is six positions.

## What the tests check

Both official examples, a window as long as the day, a day with nobody grumpy, and one hundred random days against a reference that tries every window and adds every calm minute. The lesson code counts the windows it placed so the page can state the number.

## Where it fits the row

The row holds two pointers a fixed distance apart and slides them together. This problem does the same on an array of customers, and it fails in the same way when the gap is off by one: the window is one minute short and the gain misses that minute's customers.
