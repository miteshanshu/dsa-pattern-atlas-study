# Greedy min-max balance

## Central idea and why it works

Some greedy questions are not answered by choosing a move. They are answered by carrying the whole range of states that are still possible, and by deciding at the end whether a good state survived.

The clearest case is a bracket string with wildcards. A wildcard can open, close or do nothing, so after every character there is a set of counts of still-open brackets, one for each reading of the wildcards so far. Choosing a reading now would be a guess. Carrying the smallest and the largest count instead defers the guess, and two tests settle the string: the largest count must never drop below zero, because then even the most generous opening leaves a closing bracket with nothing to close, and the smallest count must finish at zero, because then even the most generous closing leaves an opening bracket open.

The range is enough only because the reachable counts form an unbroken run. An opening bracket moves every count up, a closing bracket moves every count down and drops the counts that would go negative, and a wildcard does both plus standing still. A run stays a run under each of those, so two numbers carry the whole set.

The same shape appears wherever a state is a count with a floor and a ceiling: a fuel level that cannot go below zero, a stock level with a capacity, a window whose size is bounded. The reading is the same three lines, with the floor, the ceiling and the update replaced.

## Complexity and when to choose it

One pass over the input and two counters, so the time is linear and the extra space is constant. Keeping the set of reachable counts instead costs time proportional to the length times the number of counts, and it is the right reading when the range argument is in doubt.

Reach for it when the question is whether some choice of moves reaches a good end state, when the state is one number, and when the moves only ever push that number up or down by one. When the moves can jump by more than one, or the state is not a single number, the set reading is the safe form of the same idea.

Do not reach for it when the question asks for the best move rather than the best end state. There the chapter's exchange arguments apply, and this reading says nothing about which move to take.

## Template implementation

```java
    /** True when some reading of the wildcards makes the string valid, from the range of open counts. */
    public static boolean checkValid(String s) {
        int low = 0;
        int high = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                low++;
                high++;
            } else if (c == ')') {
                low = Math.max(0, low - 1);
                high--;
            } else {
                low = Math.max(0, low - 1);
                high++;
            }
            if (high < 0) {
                return false;
            }
        }
        return low == 0;
    }
```

## Pitfalls

- The floor matters. Without `Math.max(0, low - 1)` the small end goes negative and the final test can pass on a string that fails.
- The failure test belongs inside the loop, on the large end. Checking only at the end misses a closing bracket that arrives too early.
- The final test belongs on the small end. Asking whether the large end is zero rejects strings that a stingy reading cannot balance but a generous one can.
- The range is a compression, not a set. If a move can change the count by more than one, the counts can stop being a run, and the range can answer wrongly.

## Where to read next

- [Valid Parenthesis String With Wildcards](../21-greedy-algorithms/notes/19-valid-parenthesis-string-with-wildcards.md)
- [Why a range is enough](../21-greedy-algorithms/explanations/vpw-range.md)
- [The set reading and the two-pass reading](../21-greedy-algorithms/explanations/vpw-reachable.md)
- [Monotonic stack with a greedy pop](monotonic-stack-greedy.md), the previous row's guide
- [Chapter 21](../21-greedy-algorithms/README.md)

![Diagram: greedy min-max balance](diagrams/greedy-min-max-balance.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Keep a range of possible states] --> B[Each character updates both ends]
    B --> C[A wildcard widens the range]
    C --> D[An impossible end fails the input]
    D --> E[The range at the end decides]
```

</details>
