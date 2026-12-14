# Bracket Stack, Balance Counter and Pair Deletion

[String chapter](../05-strings/README.md) | [Repository root](../README.md)

## Choose state from information, not syntax

All three methods process brackets. They differ in what they remember and which questions that memory can answer. A [typed stack](../patterns/bracket-obligation-stack.md) remembers pending type order. A counter remembers only how many opens remain. Adjacent deletion avoids an explicit stack but repeatedly edits a working copy. The [main lesson](../05-strings/notes/17-valid-parentheses.md) provides the compiled methods.

![Diagram: bracket state](../05-strings/diagrams/bracket-state-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Need to validate nested brackets] --> B[More than one bracket type]
 B --> C[Retain pending type order with a stack]
 C --> D[One type only: identical pending needs]
 D --> E[Depth can represent the stack]
 E --> F[Need output too: count builder storage separately]
```

</details>

## Typed nesting requires ordered pending types

Use the deque for a grammar containing `()[]{}` when closing order matters. Its state is the reverse of unmatched opening order, represented as expected closers. This accepts `([])` and rejects `([)]`. Time is O(n+1); active auxiliary state is O(d+1), worst-case O(n+1). It has a simple correctness invariant and early failure, at the cost of storing each pending level.

A preallocated char stack uses the same ordering and the same proof. It avoids boxed Character entries but reserves n slots up front. Deque capacity follows growth and may have spare slots; neither should be described as using exactly d bytes. Pick the fixed array when the full size is acceptable and a primitive representation is useful, not because it changes asymptotic worst-case space.

## One type collapses the stack to depth

With only round brackets, every pending entry would be `)`. Remembering an integer depth therefore loses no type information. On an opening increment. On a close require positive depth, then decrement. End at zero. This is O(n+1) time and O(1) auxiliary space for validation alone. A negative-prefix test is still needed: final total zero does not rescue `)(`.

The [Remove Outermost Parentheses practice](../problem-sets/valid-parentheses-practice.md) uses this state on a promised valid single-type input. It also writes an output StringBuilder. Its O(1) depth state does not make the whole solution O(1) space when output storage is counted. Output can be linear. A public checked method additionally rejects malformed input rather than relying only on the promise.

## Why more counters still do not replace order

For `([)]`, round count returns to zero, square count returns to zero, and neither count needs to go negative. Yet the close at index 2 crosses an unmatched square opener. A pair of counters records the multiset of needs, not which one is next. No clever choice of independent per-type increments restores an ordering that was discarded. Use the stack when the rule is nested types.

## Deletion as an oracle, not the fast path

Every valid nonempty bracket string has an innermost adjacent pair. Remove it and repeat. Empty final state means valid. The StringBuilder implementation is easy to check on small inputs and supplies an independent baseline for testing. Its O(n squared) worst-case time comes from repeated rescans and shifts, even though only n characters are eventually deleted. It uses O(n+1) auxiliary working storage. The [worked trace](../worked-examples/bracket-stack-trace.md) compares its states with the online stack.

## Cases outside this choice

A text containing quotes or comments needs lexical rules before bracket processing. A request for the longest valid substring needs boundaries and a best-range answer, not only a boolean validator. A wildcard may represent several possible states and cannot be treated as an ordinary unmatched symbol under the same proof. Minimum insertion counts are a different objective. These related tasks are not completed by the boolean algorithm or this source row.

For interviews, begin with the input alphabet and output contract. If types are nested, retain their order. If every pending need is identical, consider a count. If checking a new implementation on short inputs, independent pair deletion is useful despite its cost. Exact problem statements, verified difficulties and increasing hints are in the [practice guide](../problem-sets/valid-parentheses-practice.md).
