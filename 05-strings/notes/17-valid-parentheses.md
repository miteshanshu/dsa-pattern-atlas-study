# Valid Parentheses

[String chapter](../README.md) | [Repository root](../../README.md)

## Read closing brackets as obligations

For `([]){}`, the opening round bracket creates a future need for `)`. The next `[` creates a more urgent need for `]`. That later obligation must be met first. This is the useful clue for a stack: the most recent unmatched opening controls the next allowed closing. Counting the three bracket types separately is not enough. `([)]` has the right totals and still closes them in the wrong order.

The source maps this row to Stack. I want to understand why that choice follows from nesting, rather than memorise bracket code. A stack keeps the order that a frequency map loses. It does not make all string problems stack problems. A flat count works for one type of bracket because then there is no type order to retain. The [detailed stack pattern](../../patterns/bracket-obligation-stack.md) explains that boundary.

## Prerequisites and exact input policy

Read [string traversal](01-string-traversal.md) and [subsequence checking](13-subsequence-checking.md) for left-to-right scans. This lesson needs only zero-based indexing, conditions and an ArrayDeque. The [Java library](../src/main/java/atlas/strings/BracketValidation.java) scans UTF-16 code units with `charAt`. Its grammar accepts only six ASCII units: round, square and curly brackets. It does not skip text, quoted strings, spaces, emoji or comments. A real programming-language parser must handle those separately.

Null library input throws NullPointerException. The empty library string is valid because it has no unfulfilled obligation. Any other non-bracket unit makes the boolean validators return false. They do not change the caller's immutable String. The [checked adapter](../src/main/java/atlas/strings/BracketJudge.java) separately enforces the official problem's nonempty length and six-symbol alphabet, so an empty input is not silently presented as an official example.

## A baseline: repeatedly remove adjacent matched pairs

Every nonempty properly nested string contains an innermost adjacent pair. Removing such a pair preserves validity of the remaining nesting. Repeat until nothing can be removed. If nothing remains, all brackets were matched. If nonempty text remains with no adjacent matched pair, it cannot be a valid bracket string. This gives a useful independent baseline without building a stack.

```java
    public static boolean byDeletion(String value) {
        Objects.requireNonNull(value, "value");
        for (int i = 0; i < value.length(); i++) if (!isBracket(value.charAt(i))) return false;
        StringBuilder pending = new StringBuilder(value);
        boolean changed;
        do {
            changed = false;
            for (int i = 0; i + 1 < pending.length(); i++) {
                if (closer(pending.charAt(i)) == pending.charAt(i + 1)) {
                    pending.delete(i, i + 2);
                    changed = true;
                    break;
                }
            }
        } while (changed);
        return pending.length() == 0;
    }
```

The helper maps an opener to its closer and returns zero otherwise. The baseline rejects all non-bracket units first, so the zero sentinel cannot accidentally pair with an embedded NUL. Each successful deletion reduces length by two. There are at most n/2 deletions. Each round may scan and shift O(n) characters, so worst-case time is O(n squared), not O(n). For many consecutive `()` pairs, repeatedly deleting from the front shifts a long suffix. A StringBuilder copy uses O(n+1) space. This is a baseline for small examples, not the choice for a hundred thousand characters.

## Keep the expected closer instead of deleting old text

On an opener, push the closer it requires. On a closing bracket, reject an empty stack or a top that differs. Otherwise pop once. At the end, accept only an empty stack. An early mismatch cannot be repaired by later input because later characters cannot change what has already closed.

![Diagram: bracket state](../diagrams/17-valid-parentheses.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read an opening round bracket] --> B[Push expected round closer]
 B --> C[Read an opening square bracket]
 C --> D[Push expected square closer above round]
 D --> E[Read square closer and pop top]
 E --> F[Read round closer and pop top]
 F --> G[End with no pending closer: valid]
```

</details>

```java
    public static boolean byDeque(String value) {
        Objects.requireNonNull(value, "value");
        Deque<Character> expected = new ArrayDeque<>();
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            char required = closer(current);
            if (required != 0) expected.push(required);
            else {
                if (!isClosing(current) || expected.isEmpty() || expected.pop() != current) return false;
            }
        }
        return expected.isEmpty();
    }
```

`ArrayDeque.push` and `pop` use the same end. Mixing `addLast` with `pop` would turn the intended stack into the wrong order. The condition tests emptiness before popping. Java short-circuit evaluation prevents an exception. The helpers also reject unsupported symbols rather than interpreting every other character as a closer.

## Why the stack result is correct

After each accepted prefix, the stack contains exactly the closing brackets needed by its still-unmatched openings. Its top is the next closer the prefix permits. This is true for the empty prefix. An opener adds one new innermost obligation at the top. A matching closer removes exactly that obligation. An empty-stack close has no opening. A mismatched close crosses nesting, so both failures are final. After the whole input, an empty stack means every opening and closing matched in order. A nonempty stack means some openings were never closed.

This invariant explains both necessary checks. Returning true after the scan without inspecting the stack accepts `((`. Checking only that the stack is empty eventually accepts crossed matches if type comparisons were omitted.

## Dry run: valid and crossed nesting

For `([]){}`, read `(` and push `)`. Read `[` and push `]`, so top-first obligations are `]`, `)`. Read `]` and remove it. Read `)` and remove it. Read `{` and push `}`. Read `}` and remove it. The scan ends empty, so true. There are two primitive groups, and no special reset is needed between them.

For `([)]`, the first two states are the same. The next symbol is `)`, while the top requires `]`. Return false at index 2. A count of total opens would still be positive here, but the order is already broken. The [trace](../../worked-examples/bracket-stack-trace.md) shows the same boundary with explicit state snapshots.

## An array-backed stack changes storage, not the proof

```java
    public static boolean byArray(String value) {
        Objects.requireNonNull(value, "value");
        char[] expected = new char[value.length()];
        int size = 0;
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            char required = closer(current);
            if (required != 0) expected[size++] = required;
            else if (!isClosing(current) || size == 0 || expected[--size] != current) return false;
        }
        return size == 0;
    }
```

Only the prefix `[0,size)` is live. Pushing writes at size and increments it. Popping decrements size before reading the former top. The empty check runs before `--size`. Unused array slots may retain old characters, but they no longer represent pending obligations. The array variant allocates n char slots even for an early mismatch. The deque grows with maximum active depth d. Both use O(n+1) worst-case space; the array version is not an O(1)-space optimisation.

The deque uses amortised constant-time end operations, so all n operations take O(n+1) total time. With an array, input scan and its n-slot allocation also take O(n+1). Deque early failures can stop after a short prefix; the array still pays for its allocation. Maximum nesting d<=n, so worst-case storage is linear. No recursive Java calls are required, even for deep nesting.

## When depth alone is enough

For one bracket type, the number of pending opens determines the entire stack because every expected closer is `)`. The practice extension removes the outer pair from every primitive valid round-bracket group. Append an opening only when depth was already positive. Decrement depth before deciding whether to append a closing. Depth returning to zero marks a primitive boundary. This is a specialised compressed state, not a substitute for typed-stack validation.

The [comparison](../../comparisons/bracket-stack-vs-balance.md) proves the difference and the [practice guide](../../problem-sets/valid-parentheses-practice.md) includes the separate implementation, official contracts and examples. Computing longest valid spans, minimum edits, wildcard substitutions or Java syntax parsing is different work. This row does not complete later source rows on those topics.

## Boundaries, mistakes and revision

The library accepts empty input, rejects a lone opener, rejects a leading closer and rejects ordinary text. Deep nesting grows the explicit stack but not the call stack. Strings of bracket characters have no numeric arithmetic that could overflow here: indices and array sizes are bounded by the String's int length. A very large allocation can still fail for memory, which is not fixed by changing a loop counter to long.

Do not sort the string, cancel nonadjacent equal-type pairs across an unmatched middle, or use total counts as proof of correct nesting. Do not copy a judge's input promises into a public library without documenting its different policy. Avoid `java.util.Stack` here when ArrayDeque supplies the needed stack operations directly.

Interview check: why is a queue wrong? It tries to close the oldest opening rather than the most recent. Why are counts wrong? They forget type order. Why accept only at empty stack? Unmatched openings are not repaired after the input ends. Why can an early mismatch stop? Its invalid prefix remains in every later extension.

Run `mvn -pl 05-strings -am test`, then `java -cp 05-strings/target/classes atlas.strings.BracketDemo`. The demo prints true, false, true and `()()()`. The [JUnit tests](../src/test/java/atlas/strings/BracketValidationTest.java) compare independent deletion oracles with both stacks, including every six-symbol string through length 7, random longer inputs and official examples. These are local checks, not a claim of an online accepted submission.
