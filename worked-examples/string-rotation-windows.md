# Tracing Rotation Windows

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## Separate the candidate window from the matcher state

The [String Rotation note](../05-strings/notes/19-string-rotation.md) proves that equal-length cyclic rotations are windows of a doubled source. This trace follows the exact bounds used by the compiled virtual matcher. A text position tells me which source unit is read. matched tells me how much of the goal agrees with the processed suffix. They are different coordinates.

![Diagram: string rotation window trace](../05-strings/diagrams/string-rotation-window-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Virtual source a a b a a"] --> B["Read a: matched becomes one"]
 B --> C["Read a: mismatch expected b"]
 C --> D["Fallback to zero then reuse current a"]
 D --> E["Read b: matched becomes two"]
 E --> F["Read a: matched becomes three"]
 F --> G["Goal aba ends at three, begins at one"]
```

</details>

## Every canonical window for abcde

The doubled text is abcdeabcde. Goal length is five, equal to source length. Start zero gives abcde. Start one gives bcdea. Start two gives cdeab. Start three gives deabc. Start four gives eabcd. A window at five is abcde again, so it adds no new rotation.

The last useful window begins at four and ends at index eight inclusive. Scanning positions zero through eight is enough, or [0,9) in half-open notation. For n=5, this is [0,2n-1). A goal at the last canonical offset must not be lost by stopping at 2n-2 exclusive.

Goal cdeab first matches at two. Goal abced never matches. Its character counts agree with abcde, but its neighboring order does not. This is an exact example of why an anagram test answers a different question.

## KMP fallback for aab and aba

Use source aab, goal aba and virtual text aabaa. Goal's longest-proper-border array is [0,0,1]. The full goal has the proper border a. Its first two prefixes have no nonempty proper border. The virtual scan needs five units, not all six units of the physical doubled string.

1. At position zero, read a with matched zero. The first goal unit agrees, so matched becomes one.
2. At position one, read another a with matched one. The expected b does not agree. Fallback gives zero. The current a then begins a new candidate, so matched is one again.
3. At position two, read b with matched one. The second goal unit agrees, so matched becomes two.
4. At position three, read a with matched two. The third goal unit agrees, matched becomes three, and the method returns true.

The match ends at position three, so its start is 3-3+1=1. Reading from source index one and wrapping gives aba. The modulo operation changes only where the text unit is read. It does not wrap the goal index. A full match returns immediately.

At position one, discarding the current a would lose the correct candidate beginning at one. KMP instead shortens the remembered prefix while keeping the text position fixed. Only after testing this unit against the remaining possible prefixes does the text position advance. The [border guide](../patterns/kmp-border-search.md) derives that invariant independently.

## Repeated blocks use different endpoints

For source abab, the full doubled text is abababab. Complete length-four self-matches begin at zero, two and four. Zero and four are trivial copies. Start two is nontrivial and proves two copies of ab.

The repeated-block method begins reading at position one and stops before position seven. Its text is bababa, the conceptual doubled string with first and last units removed. A complete length-four match can begin only at one, two or three. Thus the zero and four starts are excluded without constructing or slicing the doubled String.

For source aba, the candidate range is positions one through four, with text baab. Neither possible complete window equals aba. For source a, the method returns false before scanning because no nontrivial shift exists. The wider library empty case is also false. Do not borrow the two-empty-strings rotation convention for a repeated nonempty block.

## Reading periodicity without guessing a block

A nontrivial self-match at shift k preserves every position when moving k places around the cycle. Let d be gcd(n,k). The positions reachable by repeated k-steps form residue classes modulo d. Equal units along each class imply the whole sequence is copies of its first d units. Since k is strictly between zero and n, d is smaller than n.

For n=6 and shift four, d=2. The position cycles are 0, 4, 2 and 1, 5, 3. Each cycle must carry one value. The sequence is therefore repetitions of a two-unit block, even though the observed shift four is not the smallest period. It would be wrong to assume that every successful shift itself names the shortest repeating block.

## Debugging the bounds

First state which starts are allowed. Ordinary rotation permits zero through n-1. Repeated blocks permit one through n-1. Convert a start interval into the final text unit needed by a full length-n match. Only then write the half-open scan bounds.

Keep the multiplication in long. Keep modulo before conversion back to int. Check that pattern access never occurs after matched reaches the pattern length. The implementation returns immediately at that point. Check empty inputs before any modulo by zero. These are implementation requirements, not consequences that appear automatically from the diagram.

The [comparison](../comparisons/string-rotation-search-choices.md) explains the allocation and work choices. The [practice guide](../problem-sets/string-rotation-practice.md) links the two independent judge classes and their different official contracts.
