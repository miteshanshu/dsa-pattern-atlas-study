# Monotonic Deque Window

[Repository root](../README.md) | [Sliding Window](../10-sliding-window/README.md)

![Diagram: Monotonic deque window pattern](../10-sliding-window/diagrams/deque-window-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need best value in a moving range"] --> B
 B["Keep indices, values ordered"] --> C
 C["Expire front by index"] --> D
 D["Pop weaker tail, append"] --> E
 E["Front is the answer"]
```

</details>

[Editable diagram](../10-sliding-window/diagrams/deque-window-pattern.mmd).

## When this pattern fits

Use it when the window moves forward, the extreme value of the current window is wanted at every step, and old values must leave in the order they arrived. The lessons that apply are [Maximum in Every Sliding Window](../10-sliding-window/notes/15-maximum-in-every-sliding-window.md) and the practice problems after it.

## The rule in four lines

Store indices. Expire the front when it equals `i - k`. Pop the back while its value is smaller than the new value. Append the new index, then read the front.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Maximum of every length-k window with an index deque. Input arrays are never changed. */
public final class MonotonicWindow {
    private MonotonicWindow() { }

    /** One finished window: its first index, the winning index and value, and the deque work. */
    public record Step(int start, int winnerIndex, int maximum, int popped, int expired, List<Integer> dequeIndices) {
        public Step {
            dequeIndices = List.copyOf(dequeIndices);
            if (start < 0 || winnerIndex < start || dequeIndices.isEmpty()
                    || dequeIndices.get(0) != winnerIndex || popped < 0 || expired < 0) {
                throw new IllegalArgumentException("step");
            }
        }
    }

    /** Retained prefix of finished windows. A cap never limits the scan. */
    public record Trace(int[] maxima, int totalPopped, int totalExpired, List<Step> steps) {
        public Trace {
            Objects.requireNonNull(maxima, "maxima");
            maxima = maxima.clone();
            steps = List.copyOf(steps);
            if (totalPopped < 0 || totalExpired < 0 || steps.size() > maxima.length) {
                throw new IllegalArgumentException("trace shape");
            }
        }
        @Override public int[] maxima() { return maxima.clone(); }
    }

    private static void validate(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        if (k < 1) throw new IllegalArgumentException("k must be positive");
        if (k > nums.length) throw new IllegalArgumentException("k exceeds length");
    }

    /** O(n k) reference: scan every window. */
    public static int[] bruteForce(int[] nums, int k) {
        validate(nums, k);
        int[] out = new int[nums.length - k + 1];
        for (int start = 0; start < out.length; start++) {
            int best = nums[start];
            for (int i = start + 1; i < start + k; i++) best = Math.max(best, nums[i]);
            out[start] = best;
        }
        return out;
    }

    /** O(n) time, O(k) live space. Smaller tail values are removed, equal values stay, so the front is the earliest maximum. */
    public static int[] maxima(int[] nums, int k) {
        return trace(nums, k, 0).maxima();
    }

    public static Trace trace(int[] nums, int k, int cap) {
        validate(nums, k);
        if (cap < 0) throw new IllegalArgumentException("negative cap");
        int[] ring = new int[k];
        int head = 0, size = 0, popped = 0, expired = 0;
        int[] out = new int[nums.length - k + 1];
        List<Step> steps = new ArrayList<>();
        int stepPopped = 0, stepExpired = 0;
        for (int i = 0; i < nums.length; i++) {
            if (size > 0 && ring[head] == i - k) {
                head = (head + 1) % k;
                size--;
                expired++;
                stepExpired++;
            }
            while (size > 0 && nums[ring[(head + size - 1) % k]] < nums[i]) {
                size--;
                popped++;
                stepPopped++;
            }
            ring[(head + size) % k] = i;
            size++;
            if (i >= k - 1) {
                int start = i - k + 1;
                int winner = ring[head];
                out[start] = nums[winner];
                if (steps.size() < cap) {
                    List<Integer> snapshot = new ArrayList<>();
                    for (int j = 0; j < size; j++) snapshot.add(ring[(head + j) % k]);
                    steps.add(new Step(start, winner, nums[winner], stepPopped, stepExpired, snapshot));
                }
                stepPopped = 0;
                stepExpired = 0;
            }
        }
        return new Trace(out, popped, expired, steps);
    }
}
```

## Limits

It answers maxima of fixed length windows. For minima, flip the pop comparison; that is its own lesson. For medians or k-th values use a different structure. The proof is in [Deque Window Proof](../10-sliding-window/explanations/deque-window-proof.md).
