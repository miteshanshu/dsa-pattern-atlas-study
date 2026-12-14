# One Prefix through Three Representations

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Keep the same input while changing the view

Start with `flower`, `flow`, `flight` in that order. The [demo](../05-strings/src/main/java/atlas/strings/CommonPrefixDemo.java) executes every library method. The caller array stays in this order even after the sorted version returns.

![Diagram: One Prefix through Three Representations](../05-strings/diagrams/common-prefix-three-approaches.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["flower, flow, flight"] --> B["Scan: f and l pass"]
 B --> C["Column 2 differs; return fl"]
 C --> D["Sort: flight to flower"]
 D --> E["Extremes share fl only"]
 E --> F["Trie: shared path root-f-l"]
 F --> G["At fl choose i or o; stop"]
```

</details>

[Editable source](../05-strings/diagrams/common-prefix-three-approaches.mmd).

| Pos | flower | flow | flight | Keep |
| --- | --- | --- | --- | --- |
| 0 | f | f | f | f |
| 1 | l | l | l | fl |
| 2 | o | o | i | Stop |

Vertical scanning returns the half-open first-word slice `[0,2)`. The stop index is also the output length. Horizontal scanning begins with limit 6, compares flow and shrinks to 4, then compares flight and shrinks to 2. The accepted prefix never grows after shrinking.

Sorting a copy gives `flight`, `flow`, `flower`. Compare flight with flower. f and l agree, then i and o differ. The middle flow lies between them and cannot disagree within fl without leaving that lexical interval. The output length is again 2.

The trie inserts all three full paths. At root, only f exists. At f, only l exists. At fl, the children are o and i. Since there is more than one choice, the common walk stops before choosing either edge. It does not count how many words used the first edge and choose a majority: every word must share the answer.

## A shorter word supplies a different stopping reason

For `[flow, flower]`, columns 0 through 3 match. At column 4, the first word is finished, so the answer is flow. Sorting puts flow before flower and their extreme comparison also ends after four units. In the trie, flow is a terminal node with an e child. Terminal status stops the walk even though there is only one child.

For `[empty string, abc]`, vertical scanning has no first-word columns, horizontal retains limit zero, sorting puts the empty word first, and the trie root is terminal. All return the empty string. If the array instead contains a null, every library method rejects it before any of those early-return cases.

The executable demo prints four `fl` lines followed by `flow`. The [tests](../05-strings/src/test/java/atlas/strings/CommonPrefixesTest.java) also exercise 3375 binary triples, random code-unit inputs, reordering, late mismatch and a long nonrecursive trie path. These checks compare methods against a candidate-prefix oracle rather than treating agreement among the implementations as proof.

Revision question: why can the result be an isolated high surrogate? This trace uses letters, but the library unit is a Java char, not a visible character. If both words share only that first code unit, it is a valid prefix under the stated contract. Display-aware text needs a different contract, not a silent postprocessing fix.
