[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: zero to seven

## The positions

Eight positions, zero to seven, and each one's code is the position xored with its own half.

- Zero is `000`, and its half is zero, so its code is zero.
- One is `001`, and its half is zero, so its code is one.
- Two is `010`, and its half is one, so its code is three.
- Three is `011`, and its half is one, so its code is two.
- Four is `100`, and its half is two, so its code is six.
- Five is `101`, and its half is two, so its code is seven.
- Six is `110`, and its half is three, so its code is five.
- Seven is `111`, and its half is three, so its code is four.

The sequence is `[0, 1, 3, 2, 6, 7, 5, 4]`, which is the reflected table read downward and back up again.

## The neighbours

Each step flips one bit: zero to one flips the lowest, one to three flips the middle, three to two flips the lowest, and so on to seven to four. The last code and the first also differ in one bit, which is what makes the list a cycle rather than a path, and the build reports seven one-bit neighbours for eight values.

## Reading one back

Seven's code is seven, and folding it down gives four after one place and five after two, so seven names position five. The round trip holds on both sides.

## The same walk at other widths

- No bits is a single code, zero.
- One bit is zero then one.
- Ten bits is a thousand and twenty-four codes, and the reflection oracle builds the same list.

![Diagram: the table and its neighbours](../diagrams/gc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Zero to seven] --> B[Zero one three two six seven five four]
  B --> C[Seven neighbours flip one bit]
  C --> D[The wrap returns to zero]
```

</details>
