# Two pointers for reversed destinations

[String Reversal](../05-strings/notes/02-string-reversal.md) | [Root](../README.md)

## Central idea and recognition

A desired output maps position i to n-1-i. With a mutable indexed sequence, symmetric swaps finalize both destinations without a separate output buffer. Unlike sorted pair elimination, the proof uses ownership and a destination mapping, not an inequality between values. Duplicate values and unsorted input do not change the argument.

## Preconditions and template

Require mutable random access and an explicit unit. [reverseUnitsInPlace](../05-strings/src/main/java/atlas/strings/StringReversal.java) is the compiled char-array template: start left=0,right=n-1; while left<right, save left, copy right to left, restore saved into right, then increment left and decrement right. The method accepts empty arrays and rejects null. It changes the caller's array, not a copy.

## Template implementation

```java
    public static void reverseUnitsInPlace(char[] values) {
        Objects.requireNonNull(values, "values");
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            char saved = values[left];
            values[left] = values[right];
            values[right] = saved;
        }
    }
```

## Why it works

Before a body, all positions outside [left,right] already equal their desired reversed values, and all interior values are their original ones. The exchange establishes the mapping at both ends without changing any interior position. The next guard sees a shorter unresolved interval. On exit a remaining center maps to itself. No input clone is part of the implementation; original is only a proof name.

## Worked example and visual explanation

![Diagram: string-reversal-two-pointers](../diagrams/string-reversal-two-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input a b c d e<br/>left0 right4"] --> B["Swap outer pair<br/>e b c d a"]
 B --> C["Final destinations are0 and4<br/>left1 right3"]
 C --> D["Swap inner pair<br/>e d c b a"]
 D --> E["Final destinations now0,1,3,4<br/>left2 right2"]
 E --> F["Stop: center maps to itself"]
```

</details>

[Editable source](../diagrams/string-reversal-two-pointers.mmd).

For a b c d e, the first swap makes e b c d a, the second makes e d c b a. At left=right=2 the guard stops. This is two swaps, not five. Repeating swaps over every position would undo both pairs.

## Complexity and variants

There are floor(n/2) swaps, O(n) time and O(1) auxiliary space for the array contract. Decoding a String into an int array lets the same proof reverse code points, but that version needs O(n) storage. The tiny swap loop does not erase the allocation cost. Reversing a subrange can use adjusted bounds only after validating them; the current API reverses the entire array.

## Failure conditions and alternatives

Raw char swapping can split a supplementary pair. It is correct for a unit contract and unsuitable for a code-point contract. A streaming forward-only source cannot retrieve the right endpoint without buffering. A [stack](stack-reversal-order.md) makes that buffering explicit but uses linear space. A new output array preserves the original input at the same linear-space cost. Do not transfer this proof to sorted target-pair search, whose pointer moves remove candidate pairs for a different reason.

## Common mistakes, practice and related patterns

Save before overwriting, stop before crossing, move both endpoints, and count all temporary storage. [Easy 344](../problem-sets/string-reversal.md) asks for this mutable constant-space contract. [The contract comparison](../comparisons/string-reversal-contracts.md) and [boundary traces](../worked-examples/string-reversal-boundaries.md) show when another unit or storage model is necessary. This supplemental reversal guide does not replace earlier reviewed Two Pointers mappings or complete later source rows.
