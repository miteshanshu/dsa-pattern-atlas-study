# The same subsets in three shapes

[Backtracking](../README.md) | [Repository root](../../README.md)

## Three ways to reach the same answer

For the array 1, 2 and 3 all three shapes return the same eight subsets. They differ in where the answer is kept, in the order, and in the number of calls.

![Diagram: the three shapes of subset generation](../diagrams/generate-all-subsets-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pick or not pick"] --> B
 B["Answer at each leaf"] --> C
 C["Two to the n plus 1 minus 1 calls"] --> D
 D["Include or exclude"] --> E
 E["Answer at each call"] --> F
 F["Two to the n calls"] --> G
 G["Count by mask needs no recursion"]
```

</details>

## Pick or not pick

- The answer is kept at the leaves.
- The order is the binary order, with the lowest bit on the last item: empty, 3, 2, 2 and 3, 1, 1 and 3, 1 and 2, all three.
- For n items it makes 2^(n+1) - 1 calls, so for three items 15.
- It fits a problem that asks a question about a whole subset, because the whole subset is complete at the leaf.

## Include or exclude

- The answer is kept at every call.
- The order is the extending walk: empty, 1, 1 and 2, all three, 1 and 3, 2, 2 and 3, 3.
- For n items it makes 2 to the n calls, so for three items 8.
- It fits a problem with a start position, a fixed size, or a rule that the next item must come after the last one, such as choosing three increasing indices.

## Count by mask

- No recursion and no subsets are built.
- The masks from 0 to 2 to the n minus 1 are the subsets, and bit i chooses item i.
- It is the check on both recursions and the whole method when a problem asks only for a count.

## Which one to choose

- A problem that needs every subset as a list: either recursion, and the pick form if the order of the binary counting is wanted.
- A problem that fixes the size of the subset or the order of the indices: the include or exclude loop, with a stop at the size.
- A problem that asks for a number and whose values fit in bits: a mask count, and then no list is ever built.
- A problem whose items are too many for 2 to the n: neither, and the problem needs a different idea such as dynamic programming over a state.

## The same numbers in the lesson

For three items the pick form makes 15 calls and the include form 8, and both reach a depth of 3. For four items the numbers are 31 and 16, with a depth of 4 and 16 subsets. The gap grows with n, and at n equal to 16 it is 131071 calls against 65536.
