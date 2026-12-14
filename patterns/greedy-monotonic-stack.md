# Greedy + Monotonic Stack

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/14-remove-k-digits.md) | [Root](../README.md)

## Central idea and why it works

A greedy choice is a decision that is safe to make now because no later choice can undo its benefit. The monotonic stack is the structure that lets a pass make that choice at the moment the evidence arrives: the top of the stack is the last decision still open, and the arriving element is the evidence that closes it.

The pattern shows up when the answer is a subsequence of the input, kept in order, and the question is which elements to drop. A smaller element arriving behind a larger one makes the larger one the wrong choice, so the stack pops it and the pass never has to look back again. What the stack adds to plain greed is the ability to unmake earlier decisions in the right order, latest first, which is exactly the order in which they became doubtful.

The budget is the part that turns this into a different pattern from the histogram rows. There the pop is forced by geometry, and here it is rationed: every pop spends one unit of a limit, so the pass has to know when to stop being greedy. When the budget runs out the stack keeps everything after it, which is why the tail of the answer is often untouched.

![Diagram: The greedy pop and its budget](diagrams/greedy-monotonic-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A smaller digit arrives"]
 A --> B["The larger one is removed"]
 B --> C["The budget shrinks"]
 C --> D["The end is trimmed"]
 D --> E["The smallest number stays"]
```

</details>

## Complexity and when to choose it

One read and at most one push and one pop per element, so the time is the length of the input and the space is the largest stack, which is the length for a sequence that never pops.

Choose it when the answer is an ordered subsequence and dropping an element is a local decision: the smallest number after k removals, the smallest subsequence with a letter count, the most competitive subsequence of a fixed length. Choose a plain scan instead when no element is ever dropped, and choose a heap when the answer needs the best few elements and order does not matter.

## Template implementation

The row's engine: one pass, one budget, one trim.

```java
    public static KResult stack(String num, int k) {
        Deque<Character> kept = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        int budget = k;
        for (int i = 0; i < num.length(); i++) {
            char digit = num.charAt(i);
            reads++;
            while (!kept.isEmpty() && budget > 0 && kept.peek() > digit) {
                kept.pop();
                pops++;
                budget--;
            }
            kept.push(digit);
            pushes++;
        }
        StringBuilder built = new StringBuilder();
        for (Iterator<Character> it = kept.descendingIterator(); it.hasNext();) {
            built.append(it.next());
        }
        int remaining = budget;
        if (remaining > 0) {
            built.setLength(built.length() - remaining);
        }
        String trimmed = built.toString();
        int start = 0;
        while (start < trimmed.length() && trimmed.charAt(start) == '0') {
            start++;
        }
        trimmed = trimmed.substring(start);
        if (trimmed.isEmpty()) {
            trimmed = "0";
        }
        return new KResult(trimmed, pops + remaining, reads, pushes, pops);
    }
```

## Where it goes wrong

- Popping without checking the budget, which removes more than allowed.
- Stopping at the budget and forgetting the leftover, which leaves the number larger than it has to be.
- Popping on equal elements, which spends a removal for no gain.
- Trimming zeros during the pass instead of after it, which lets a front zero stop evicting the digit behind it.
- Returning an empty string instead of a single zero when everything is removed.

