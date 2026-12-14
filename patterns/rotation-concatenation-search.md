# Concatenation + Substring Search for Rotation

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## Make every cyclic split visible once

The pattern changes the representation of the search space. A cyclic string has no permanent starting point. A linear String does. By joining the source with itself, a window can cross the old boundary without any special comparison rule. Every rotation becomes an ordinary contiguous window.

The exact source label is Concatenation + Substring Search. Neither half alone solves the problem. Concatenation creates the candidate windows; exact search checks whether one equals the goal. The [String Rotation note](../05-strings/notes/19-string-rotation.md) gives compiled baseline, concrete doubled-text and virtual-text implementations.

Recognition clues are a fixed-length sequence, cyclic movement and preserved relative order. Phrases such as moving the first unit to the end or changing the starting point fit. Arbitrary permutation, reversal, deletion or substitution does not. Those changes create sequences that need not be windows of two original copies.

![Diagram: split and window proof](../05-strings/diagrams/rotation-concatenation-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A source split into prefix A and suffix B"] --> B["A left shift at the split produces B then A"]
 B --> C["Doubled source is A B A B"]
 C --> D["Window beginning after the first A is B A"]
 D --> E["Search only equal length goals"]
 E --> F{"An exact window exists?"}
 F -->|Yes| G["A cyclic rotation exists"]
 F -->|No| H["No rotation preserves this order"]
```

</details>

## Preconditions and proof

First verify equal lengths. Let n be the source length and k a canonical shift in [0,n). Split source into prefix A of length k and suffix B. One rotation is B A. In source+source, written A B A B, the length-n window beginning at k is B A. Thus every valid rotation has a matching window.

Conversely, any length-n window beginning at k<n takes the suffix B of the first source and the prefix A of the second. Nothing else can enter that window. It is exactly the result of moving A to the end. Thus every matching window corresponds to an allowed rotation. Both directions are needed. Showing only that rotations appear does not rule out false candidates unless lengths and window boundaries are also fixed.

For empty input there are no nonempty canonical offsets. The educational library handles two empty strings directly as equal rotations. Official Rotate String excludes this case. Null is invalid. Input units are UTF-16 code units, so the mathematical sequence is a sequence of char values rather than a promise about visible characters.

The exact concrete reduction below delegates matching to the repository's tested KMP implementation. It is a method excerpt from StringRotations, with the shared null validator and imports supplied by that class.

## Template implementation

```java
    public static boolean byConcatenation(String source, String goal) {
        validate(source, goal);
        int n = source.length();
        if (n != goal.length()) return false;
        if (n == 0) return true;
        Math.multiplyExact(n, 2); // Reject length overflow before allocating.
        int start = SubstringSearch.kmp(source + source, goal);
        return start >= 0 && start < n;
    }
```

For a short task, an ordinary contains expression may communicate the reduction. It does not by itself prove a worst-case linear bound for the platform matcher. Here the algorithm is explicit. The existing [KMP guide](kmp-border-search.md) derives prefix borders, fallback and its amortized scan bound. That supporting guide does not replace the rotation proof or complete this source row by association.

A direct scan of all offsets is a useful alternative when inputs are small. It has no concatenation or prefix-array allocation, but can use quadratic work. An explicit doubled KMP scan has linear work and linear auxiliary storage. A virtual doubled KMP scan keeps the same work and prefix-array space while removing the extra text copy. These choices preserve the same logical candidate set.

## A complete example

For source abcde, the canonical windows in abcdeabcde begin at offsets zero through four. They are abcde, bcdea, cdeab, deabc and eabcd. Goal cdeab matches at two, so moving ab to the end is enough. Goal abced has the same characters but is absent because it changes the cyclic order.

The window at five is abcde again. It adds no new rotation. A virtual implementation can stop after consuming 2n-1 units, because the final useful start n-1 needs units only through index 2n-2. The half-open scan range is [0,2n-1). Its arithmetic is performed in long before multiplication or addition can overflow int.

At each KMP position, matched counts an exact prefix agreement, not a hash probability. When a mismatch occurs after a long prefix, only suffixes that are also pattern prefixes remain possible. The prefix table lists the longest candidate, and repeated fallback visits shorter borders. Text positions are never rescanned. This is where the linear bound comes from; doubling alone does not supply it.

## Nontrivial self-rotation and periodic blocks

For repeated-block recognition, search the original string inside its doubled text but exclude starts zero and n. A match at a shift k with 0<k<n means the sequence is unchanged by that cyclic shift.

Why does that imply repeated blocks? Let d=gcd(n,k). Repeatedly adding k modulo n visits exactly the positions in one residue class modulo d. Equality under the shift makes all positions in that class equal. Therefore the string is repetitions of its first d units. Since k is nontrivial, d<n, so there are at least two copies. Conversely, if a block of length d repeats, shifting by d gives a nontrivial self-match. This proves the related reduction rather than relying on a memorized expression.

The implementation scans virtual positions [1,2n-1). A length-n match can begin only from one through n-1. Starting at one removes the first trivial copy; excluding the final text unit removes the complete window beginning at n. A length-one string has no such start and returns false. Empty input also returns false because the repeated block must be nonempty and used at least twice.

## Costs and failure conditions

With KMP, constructing the border table costs O(n), scanning at most 2n units costs O(n), and the border table uses O(n) space. Concrete concatenation adds another O(n) text allocation. Virtual text does not reduce prefix storage to constant space. The direct offset baseline uses O(n squared) work and O(1) auxiliary space.

This pattern fails if the transformation changes sequence length or does more than cyclic movement. It also fails if the required notion of equality differs from exact code-unit equality, for example normalization-insensitive text, case folding with length changes or grapheme-level movement. Decide those contracts before applying the reduction. A substring match with the wrong unit or normalization rule can be exact for the implementation and wrong for the requested task.

Do not silently change the source to a sorted representation. Sorting destroys cyclic order. Do not infer that one match gives the unique rotation count when repeated units exist. Do not label an exact KMP result probabilistic or call a hash collision check equivalent unless every candidate is verified.

## Variants, practice and related methods

The same window argument applies to an array treated as a fixed sequence, provided equality and indexing are defined. It also supports checking whether two circular representations describe the same oriented cycle. Reversing orientation is another operation and needs a separate check, not a hidden extension of rotation.

Rotate String 796 directly tests equal-length rotation. Repeated Substring Pattern 459 tests a nontrivial self-rotation. Both current official tasks are Easy and free. The [practice guide](../problem-sets/string-rotation-practice.md) separates their constraints, hints and original Java judges. The [strategy comparison](../comparisons/string-rotation-search-choices.md) compares offset scans, concrete concatenation, virtual search and periodicity checks. The [worked trace](../worked-examples/string-rotation-windows.md) checks both endpoint ranges on actual values.
