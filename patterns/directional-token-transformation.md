# Directional token transformation

[Main guide](../05-strings/notes/22-string-transformation.md) | [Repository root](../README.md)

![Diagram: transformation directional proof](../05-strings/diagrams/transformation-directional-proof.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same non-X sequence"] --> B["Every L target is at or left of source"]
 B --> C["Every R target is at or right of source"]
 C --> D["Settle L from left to right"]
 D --> E["Settle R from right to left"]
 E --> F["Only XL and RX swaps
Target reached"]
```

</details>

## Recognition and preconditions

Use this pattern when empty slots can exchange with adjacent tokens, each token type has one allowed direction, and tokens cannot cross. Here XL becomes LX and RX becomes XR. This is not arbitrary swapping and not replacement. Two pointers match ordered token occurrences while ignoring empty positions.

Removing X preserves the sequence of L/R tokens. A matched L must finish no further right than it starts; a matched R must finish no further left. Those checks are necessary because each legal swap preserves token order and changes the moving token by one position in its permitted direction.

## Prove a schedule exists

Settle L tokens from left to right at their target positions. Earlier L tokens are already left of the current destination. A preceding R cannot block the interval the current L must cross: its source is no further right than its own target, and that target is left of the current L's target because token order agrees. Later tokens are after this L in token order. Thus every position between this L and its target is X after earlier L moves. Move it left by adjacent XL swaps.

After all L tokens are settled, settle R tokens from right to left. Any L that follows this R in token order has its target after this R's target, so it cannot block the rightward interval. Earlier R tokens lie before it, and later R tokens are already at their later target positions. The interval is X. Move this R right by RX swaps.

Each phase preserves the already fixed tokens and terminates because a move reduces a token's remaining distance by one. At the end every token has its target position. The remaining positions are X. This proves sufficiency, rather than merely testing an invariant on examples.

## Keep decision and construction separate

The [decision implementation](../05-strings/src/main/java/atlas/strings/StringTransformation.java) advances each pointer at most n times, with O(n) time and O(1) auxiliary words after O(n) validation. It does not materialise stripped copies. The bounded plan builder uses a mutable char array and an immutable copy of recorded swap indices. If K swaps are returned, it costs O(n+K) time and O(n+K) storage including the output. K can be quadratic: one hundred R tokens followed by one hundred X slots need 10000 swaps to exchange those blocks.

Every legal move changes the position of exactly one token by one in its only allowed direction. Therefore any successful sequence has exactly the sum of the matched token displacements. The constructed witness reaches the target with that many moves. This is a property of these restricted moves, not a minimum-swap theorem for arbitrary strings.

## Failure cases and alternatives

LR to RL fails order even though counts agree. LX to XL fails direction even though stripped sequences agree. X to L fails token identity/count. A transformation allowing token crossing invalidates this proof. A transformation permitting both directions changes the position tests. Obstacles, labelled empty slots or weighted moves require new reasoning.

Use BFS only to enumerate tiny complete move graphs as an oracle. Use prefix DP for deletion choices, and a different edit model for replacements or insertions. See the [worked witness](../worked-examples/string-transformation-legal-moves.md), [comparison](../comparisons/string-transformation-matching-vs-dp.md) and [practice](../problem-sets/string-transformation-practice.md).


## Template implementation

```java
    public static boolean canMoveLR(String start, String target) {
        lr(start);
        lr(target);
        if (start.length() != target.length()) return false;
        int n = start.length(), i = 0, j = 0;
        while (true) {
            while (i < n && start.charAt(i) == 'X') i++;
            while (j < n && target.charAt(j) == 'X') j++;
            if (i == n || j == n) return i == n && j == n;
            char token = start.charAt(i);
            if (token != target.charAt(j)) return false;
            if (token == 'L' && i < j) return false;
            if (token == 'R' && i > j) return false;
            i++;
            j++;
        }
    }
```

The lr helper validates both complete inputs, allows empty strings and caps length at 10000. The official adapter also requires equal, nonempty lengths. The method returns only reachability; use the bounded plan builder when legal swap indices are needed.
