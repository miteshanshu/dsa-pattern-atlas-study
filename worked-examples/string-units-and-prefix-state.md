# String units and processed-prefix states

[Source 05.01](../05-strings/notes/01-string-traversal.md) | [Root](../README.md)

## One text, two legal traversals

Use `A\uD83D\uDE00A`. Units at offsets 0,1,2,3 are 0041, D83D, DE00, 0041. The unit target D83D matches at 1. The unit loop still visits 2 because the low surrogate is an independent unit for that method. It finishes at 4 with count 1.

The code-point target 1F600 starts at 0 with count 0. Read 0041, width 1, next offset 1. Read 1F600 from the high/low pair, width 2, count 1, next offset 3. Read 0041, width 1, next offset 4. No value is read twice. The low half is not separately visited. Both loops are correct for their own promise.

For an isolated D83D followed by X, codePointAt(0) returns D83D, not an error and not a supplementary value. Width is 1. The next visit reads X. This library explicitly preserves that Java behavior.

## Current word is not the latest word

![Diagram: string-prefix-states](diagrams/string-prefix-states.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input A, space, space, b, b, space<br/>Start current 0 and last 0"] --> B["A gives current 1 and last 1"]
 B --> C["Both spaces reset current only<br/>current 0 and last 1"]
 C --> D["First b gives 1 and 1<br/>Second b gives 2 and 2"]
 D --> E["Trailing space gives 0 and 2<br/>Return last, not current"]
```

</details>

[Editable source](diagrams/string-prefix-states.mmd).

Before processing anything, current=0, last=0. After A the letter suffix has length 1 and is also the latest word. A space ends that suffix, so current becomes 0. last remains 1. A second space changes nothing else. The first b starts a new suffix of length 1 and replaces last with 1. The second b extends both to 2. The trailing space ends the suffix but cannot erase the last word. Return 2.

For all spaces, current and last remain 0. The local API supports that extension even though judge 58 guarantees at least one word. For a tab anywhere in the input the library throws IllegalArgumentException. It does not return a plausible last-word answer after skipping an invalid prefix.

## Local conversion and boundaries

For `@AZ[az`, @ stays @, A becomes a, Z becomes z, [ stays [, a stays a and z stays z. The output is `@az[az`. Check the uppercase bounds before arithmetic. Non-ASCII uppercase e-acute is unchanged under this contract. A general lowercase API would be a different promise.

## Why these states are enough

An occurrence count needs only the number of matches so far. A conversion needs one destination position for each processed source unit. Last-word length needs the active suffix length plus the most recent nonempty length. None needs to save every earlier word. These are O(1) scalar states except the required output buffer for conversion. The [compiled tests](../05-strings/src/test/java/atlas/strings/StringTraversalTest.java) compare exhaustive short UTF-16 strings and seeded full-range strings with independent array/stream oracles.
