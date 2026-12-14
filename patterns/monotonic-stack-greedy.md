# Monotonic stack with a greedy pop

## Central idea and why it works

A stack that is kept in order, plus a rule for when to pop, answers a family of questions about the smallest or largest sequence that can be built from a string or a list. The pop rule is the greedy step, and the order the stack maintains is what makes it safe.

The clearest case is removing digits to make the smallest number. An earlier digit is worth ten times the one after it, so a digit is an improvement to drop exactly when the digit after it is smaller. The stack pops while its top is larger than the digit being read, which keeps the kept digits non-decreasing, and any removals left at the end come off the tail because the digits are already in order.

The same shape answers two neighbours. A smallest subsequence of distinct characters pops a larger character only when another copy of it comes later, which is a last-occurrence test rather than a plain comparison. Cancelling adjacent duplicates is the same stack with equality as the whole rule.

## Complexity and when to choose it

Each item is pushed once and popped at most once, so the time is linear and the extra space is the stack.

Reach for it when the answer is a subsequence or a string built in order, and the decision to drop an earlier item depends on what comes after it. When the decision depends on a count that can be exhausted, such as a number of removals, the pop rule carries that count. When the answer depends on the values rather than the order, the stack is the wrong shape.

## Template implementation

```java
    /** The same answer by choosing each place from the smallest digit in its window. */
    public static String removeByWindow(String num, int k) {
        int keep = num.length() - k;
        if (keep <= 0) {
            return "0";
        }
        StringBuilder out = new StringBuilder();
        int start = 0;
        int left = k;
        for (int place = 0; place < keep; place++) {
            int limit = Math.min(num.length() - 1, start + left);
            int best = start;
            for (int i = start; i <= limit; i++) {
                if (num.charAt(i) < num.charAt(best)) {
                    best = i;
                }
            }
            out.append(num.charAt(best));
            left -= best - start;
            start = best + 1;
        }
        return trim(out.toString());
    }
```

## Pitfalls

- The removals can run out before the scan ends, and the tail then has to be trimmed. A reading that only pops misses the rising case.
- Leading zeros are dropped after the removals, and an answer that empties is zero rather than the empty string.
- A pop rule that ignores whether the item comes again can drop something the answer needs, which is the difference between the digit problem and the distinct-subsequence problem.

## Where to read next

- [Remove K Digits](../21-greedy-algorithms/notes/18-remove-k-digits.md)
- [Why the pop is the greedy step](../21-greedy-algorithms/explanations/rkd-stack.md)
- [The window reading](../21-greedy-algorithms/explanations/rkd-window.md)
- [Last occurrence tracking](last-occurrence-tracking.md), the previous row's guide
- [Chapter 21](../21-greedy-algorithms/README.md)

![Diagram: monotonic stack with a greedy pop](diagrams/monotonic-stack-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read the items in order] --> B[Keep them on a stack]
    B --> C[Pop while the rule holds]
    C --> D[Push the item]
    D --> E[Finish the stack at the end]
```

</details>
