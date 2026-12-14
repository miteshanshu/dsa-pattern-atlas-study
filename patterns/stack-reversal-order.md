# Stack reversal order

[String Reversal](../05-strings/notes/02-string-reversal.md) | [Root](../README.md)

## Central idea, recognition and preconditions

A stack removes the most recently added item first. To reverse a finite forward-read sequence, push every item and then pop until empty. The last input becomes the first output. This fits a forward-only input when buffering is allowed. It does not satisfy a constant-extra-space constraint for arbitrary-length input.

Choose the item type before pushing. A Character stack reverses UTF-16 units. An Integer stack of decoded code points keeps an existing supplementary pair as one item. Neither is a grapheme stack. Null input is rejected by the compiled methods; an empty input produces an empty result without a pop.

## Template implementation

```java
    public static void reverseUnitsWithStack(char[] values) {
        Objects.requireNonNull(values, "values");
        Deque<Character> stack = new ArrayDeque<>();
        for (char value : values) stack.push(value);
        for (int i = 0; i < values.length; i++) values[i] = stack.pop();
    }
```

The [compiled class](../05-strings/src/main/java/atlas/strings/StringReversal.java) contains reverseUnitsWithStack and reverseCodePointsWithStack. Both use Deque with ArrayDeque. Push uses the front, and pop removes that same front. The point method advances the String offset by Character.charCount(value), then uses appendCodePoint on pop. Advancing every offset by one or casting a popped int to char would break the selected unit contract.

## Correctness and dry run

After k pushes, the stack from top to bottom is exactly the consumed input prefix in reverse order. This holds for zero items. Pushing the next item places it before every older item, preserving that property. After all pushes, the stack is the reversed input. Each pop extends the output by the next required item. After n pops every output position is correct and the stack is empty.

![Diagram: stack-reversal-order](../diagrams/stack-reversal-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read a then b then c"] --> B["Push at front<br/>top c, then b, then a"]
 B --> C["Pop c to output0<br/>top is now b"]
 C --> D["Pop b to output1<br/>top is now a"]
 D --> E["Pop a to output2<br/>stack empty, output c b a"]
```

</details>

[Editable source](../diagrams/stack-reversal-order.mmd).

For a,b,c, the stack evolves top-first: a; b,a; c,b,a. Pop c, then b, then a. Both push and pop must use the same end. Adding at the back and removing at the front would make a queue and return a,b,c instead.

## Complexity, strengths and limits

For n units, there are n pushes and n pops. ArrayDeque's relevant operations are amortized O(1), so total time is O(n), and n retained entries require O(n) auxiliary space. For m decoded values, the stack stores O(m) entries; the String result also requires O(n) storage. Boxing costs memory and runtime constants. The array version pushes everything before overwriting any cell, so no future input is lost.

A stack demonstrates order reversal clearly and works with a forward-only producer. It cannot reverse an unbounded stream with finite storage while emitting its last item first. Recursion also stores pending items on a call stack, but deep recursion risks stack overflow and does not become constant-space. Indexed mutable arrays are better served by [symmetric pointer swaps](string-reversal-two-pointers.md) when constant workspace matters.

## Variants and failure conditions

A stack of grapheme clusters would need a verified segmentation policy before pushing. Parenthesis matching also uses a stack, but it stores unresolved obligations and checks matching types instead of indiscriminately reversing input. That later source row is not covered here. A monotonic stack discards dominated items, which this reversal algorithm must never do because every item belongs in the output.

## Practice, common mistakes and related patterns

[Easy 344](../problem-sets/string-reversal.md) is a useful rejection test: stack output is right, but the linear storage violates its O(1) requirement. Use the pointer solution for submission. Guard empty pops, push all mutable-array input before writing output, and retain surrogate pairs as numeric values when that is the contract. See [reversal contracts](../comparisons/string-reversal-contracts.md) and [boundary traces](../worked-examples/string-reversal-boundaries.md). The generic Stack source label is reviewed here only for 05.02; no later Stack occurrence becomes complete automatically.

API facts: ArrayDeque and Deque.
