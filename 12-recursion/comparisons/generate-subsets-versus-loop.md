# Include or exclude, the loop form, and a loop over masks

[Recursion](../README.md) | [Repository root](../../README.md)

## Four ways to list every subset

- The plain form: two calls for each item, recorded when the items run out.
- The loop form: each call records its subset and then includes each later item in turn.
- The form for repeated values: the plain form on sorted items, with the exclude call jumping past a run of equal values.
- A loop over masks: a number from 0 to `2^n - 1` has `n` bits, and each bit says whether one item is included.

The first, second and fourth list the same `2^n` subsets. The tests compare the plain form with a mask loop for every size from 0 to 12, in the same order, and compare the loop form with it as sets of text lines for the same sizes. They compare the form for repeated values with a mask loop that keeps each sorted list once, for 500 random lists of values from 0 to 3, and compare the guarded form with a mask loop that keeps the subsets with the exact sum, for 500 random lists.

## Calls and subsets

- 3 items: the plain form makes 15 calls and the loop form 8, both for 8 subsets.
- 16 items: the plain form makes 131071 calls and the loop form 65536, both for 65536 subsets.
- The items `1 2 2`: the plain form lists 8 subsets with 15 calls, and the form for repeated values lists 6 with 11 calls.
- The items `1 2 3 4` and the target 5: the plain form would make 31 calls, and the guarded form makes 22.

The loop form makes about half the calls of the plain form because it does not need a call that only ends. Its depth is at most `n + 1`, the same as the plain form.

## Where each wins

The loop form is the usual choice for listing every subset, since it makes one call for each subset, and it is easy to attach a record at every call, for example when a problem asks for every subset of a given size. The plain form wins when each item has its own include test and its own state, as in problem 1239 where an included word adds its letters to a mask, because the test and the undo sit next to each other. The form for repeated values wins when the items repeat and the answer must not. A mask loop is short and has no stack, and it is the choice when nothing needs a test or a cut. It cannot stop early, since it builds each mask whole.

## The cost

The recursion and the mask loop both take time that grows as `2^n`. A mask loop walks `n` bits for each mask, so up to 1048576 steps for 16 items. A recursion with a refusal test can do far less when the test cuts branches, and no more than the plain form when it cuts none.

![Diagram: the forms](../diagrams/generate-subsets-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain: two calls per item"] --> B
 B["Loop: every call is a subset"] --> C
 C["Repeated values: skip the run"] --> D
 D["Guarded: refuse on a sum"] --> E
 E["Mask loop: one bit per item"]
```

</details>

## Measured against the tests

The three practice classes are compared with different methods: sorting the prices for 2706, and loops over masks for 1239 and 1601. The sort is a different method from the recursion and does not share its idea. A mask loop is a different method from the recursion, though both enumerate subsets, so the oracles for 1239 and 1601 share the idea of the solution and not its code.
