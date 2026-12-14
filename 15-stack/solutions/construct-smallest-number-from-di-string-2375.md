[Stack](../README.md) | [Repository root](../../README.md)

# 2375 Construct Smallest Number From DI String

## What the problem asks

A string of the letters I and D, and the answer is the smallest string of digits, no digit used twice, that rises at every I and falls at every D. The official statement is at https://leetcode.com/problems/construct-smallest-number-from-di-string/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The smallest answer uses the digits from one up to the length of the pattern plus one, in some order, because any larger digit can be replaced by a smaller unused one.

</details>

<details>
<summary>Hint two</summary>

A run of D wants its digits in decreasing order, so the digits of that run should be held back and released in reverse rather than placed as they come.

</details>

<details>
<summary>Hint three</summary>

Pushing each next digit on a stack and pouring the stack out at every I, and once more at the end, gives the longest run of D the smallest digits and never needs a backtrack.

</details>

## The solution

The pass pushes each digit in increasing order and pours the stack out whenever an I arrives or the pattern ends.

```java
    public static String smallestNumber(String pattern) {
        StringBuilder answer = new StringBuilder();
        Deque<Integer> waiting = new ArrayDeque<>();
        int n = pattern.length();
        for (int i = 0; i <= n; i++) {
            waiting.push(i + 1);
            if (i == n || pattern.charAt(i) == 'I') {
                while (!waiting.isEmpty()) {
                    answer.append(waiting.pop());
                }
            }
        }
        return answer.toString();
    }
```

The pour at the end is not optional: a pattern that finishes with D leaves its last run on the stack, and without that final pour the answer is short.

## Complexity

Each digit is pushed once and popped once, so the time is linear in the length of the pattern and the space is the longest run of D.

## Where it goes wrong

- Forgetting the pour after the last letter, which drops the final run.
- Pouring at every letter instead of only at I, which places the digits in increasing order and breaks every D.
- Placing digits greedily without the stack, which needs a backtrack when a run of D turns out to be longer than expected.
- Using digits above the length of the pattern plus one, which is never needed for the smallest answer.
- Reusing a digit, which the problem forbids and the push order prevents.

![Diagram: Digits rise in order](../diagrams/ss-solution-2375.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Digits rise in order"]
 A --> B["A run of D waits"]
 B --> C["An I pours the run"]
 C --> D["The end pours the rest"]
```

</details>

