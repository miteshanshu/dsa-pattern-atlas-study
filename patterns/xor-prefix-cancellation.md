# XOR Cancellation

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: XOR Cancellation pattern](../11-prefix-sum-and-difference-arrays/diagrams/xor-cancellation-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["x ^ x = 0, x ^ 0 = x"] --> B
 B["Keep the running XOR to each boundary"] --> C
 C["Range XOR = boundary ^ boundary"] --> D
 D["Equal boundaries close a zero-XOR run"]
```

</details>

[Editable diagram](../11-prefix-sum-and-difference-arrays/diagrams/xor-cancellation-pattern.mmd).

## When this pattern fits

Use it when a question asks about the XOR of runs of a fixed array: answering many range queries, as in problem 1310, or counting runs whose XOR is 0, as in problem 1442, where equal halves of a run mean the whole run XORs to 0. The lesson that applies is [Prefix XOR](../11-prefix-sum-and-difference-arrays/notes/10-prefix-xor.md). The PDF names this technique XOR Cancellation, and this guide reads that name as: every value is its own inverse under XOR, so a shared prefix appearing in two boundaries cancels. If the operator is addition rather than XOR, use the prefix sum guides instead.

## The rule

Keep `pre[j]`, the XOR of the first `j` values, with the seed `pre[0] = 0`. The XOR of `arr[l..r]` is `pre[r + 1] ^ pre[l]`, because the shared prefix appears in both boundaries and cancels. Two boundaries with equal prefix XORs close a run whose total XOR is 0; count such pairs before recording each boundary so no boundary pairs with itself. A zero-XOR run from boundary `l` to boundary `r` offers `r - l - 1` internal splits, which a count and a position sum per prefix value accumulate in one pass. The [proof page](../11-prefix-sum-and-difference-arrays/explanations/prefixxor-proof.md) carries the algebra, and the [ledger](../11-prefix-sum-and-difference-arrays/worked-examples/prefixxor-ledger.md) traces the sample.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: build the prefix XORs of an array so the XOR of any range falls out of one cancellation. */
public final class PrefixXorTemplate {
    private PrefixXorTemplate() { }

    /** The prefix XORs of arr: pre[0] is 0 and pre[i + 1] is pre[i] ^ arr[i]. */
    public static int[] prefixXors(int[] arr) {
        int[] pre = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) pre[i + 1] = pre[i] ^ arr[i];
        return pre;
    }

    /** The XOR of arr[left..right], from the prefix XORs. */
    public static int rangeXor(int[] arr, int left, int right) {
        int[] pre = prefixXors(arr);
        return pre[right + 1] ^ pre[left];
    }
}
```

## Limits

The build is O(n) and each query O(1), but a single one-off question is cheaper walked directly; the prefix pays only when questions repeat. XOR is bitwise, so values stay inside the `int` range with no carry and no `long`, unlike the additive prefix sums. The right boundary sits one past the run: `pre[r + 1] ^ pre[l]`, never `pre[r]`. A window with two edges does not apply, because XOR flips bits either way as an edge moves. The [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/prefixxor-versus-walks.md) sets the prefix next to direct walks.

## Scope of this review

This guide is written and reviewed for Atlas row 11.10 (Prefix XOR) only. The PDF also maps the technique to row 17.09 (Find Single Number) in the bit manipulation chapter, which is not yet reviewed; that row will extend or replace this guide when it is built.
