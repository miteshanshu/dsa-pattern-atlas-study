# Reversal boundary traces

[String Reversal](../05-strings/notes/02-string-reversal.md) | [Root](../README.md)

## Saved value and center

Start a,b,c,d. Save a, copy d into slot 0, then put saved a into slot 3: d,b,c,a. Next save b, copy c into slot 1 and put b into slot 2: d,c,b,a. Endpoints now cross. If I had read slot 0 after overwriting it instead of saving a first, both ends would become d and a would be lost. For a,b,c, one swap leaves the center b in place. For empty input, right=-1 and no cell is accessed.

## Same output, different storage

A unit stack reads a,b,c,d before any write. Its top-first state is d,c,b,a. Pops write d,c,b,a into the original array. This matches pointer output, but four entries were retained. It fails a constant-workspace requirement even though it returns void and changes the caller's array. Mutation and auxiliary space are separate properties.

## Supplementary pair

Input0041,D83D,DE00,0042 represents A, U+1F600, B. Unit reversal emits0042,DE00,D83D,0041. Code-point reversal decodes0041,1F600,0042, reverses to0042,1F600,0041 and encodes0042,D83D,DE00,0041. The point stack gives the same result as point pointers because it pushes and pops exactly those three numeric values.

## Malformed input can change the next decoding

![Diagram: string-reversal-boundaries](../diagrams/string-reversal-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input units DC00 D800<br/>two unpaired surrogate values"] --> B["Decode two items<br/>DC00 then D800"]
 B --> C["Reverse and encode<br/>D800 DC00"]
 C --> D["Output now decodes as one pair<br/>U10000"]
 D --> E["Reverse that one item again<br/>D800 DC00 remains unchanged"]
 E --> F["Not equal to initial units<br/>code-point double reversal fails here"]
```

</details>

[Editable source](../diagrams/string-reversal-boundaries.mmd).

DC00,D800 is initially a low surrogate followed by a high surrogate. Java decodes each separately. Reversing the two values emits D800,DC00, which is a valid pair for U+10000. A second point reversal sees one item and leaves that pair unchanged. The first two units are not recovered. The tests deliberately reject a universal code-point involution claim. Raw-unit reversal twice still restores the original DC00,D800 because its unit boundaries never change.

## Combining sequence and empty stack

For a,U+0301,b, code-point reversal emits b,U+0301,a. The accent may visually attach to b. Keeping a supplementary pair together does not keep a base and its combining marks together. For an empty String, the stack remains empty and the output builder is empty; a while-not-empty guard prevents an invalid pop. Neither case needs a fabricated character or sentinel.

[The comparison](../comparisons/string-reversal-contracts.md) explains the contract choices. [Tests](../05-strings/src/test/java/atlas/strings/StringReversalTest.java) use independent backward decoding, exhaustive short unit sequences and seeded scalar/random-unit inputs. No display rendering is used as an oracle for the exact unit results.
