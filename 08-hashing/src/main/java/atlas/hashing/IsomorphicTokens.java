package atlas.hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Position-preserving bijections between observed integer symbols. */
public final class IsomorphicTokens {
    private IsomorphicTokens() { }

    /** Baseline: equality must agree for every pair of positions. */
    public static boolean byPositionPairs(int[] source, int[] target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        if (source.length != target.length) return false;
        for (int i = 0; i < source.length; i++)
            for (int j = 0; j < i; j++)
                if ((source[i] == source[j]) != (target[i] == target[j])) return false;
        return true;
    }

    /** A fresh immutable witness; empty Optional means no bijection exists. */
    public static Optional<Map<Integer, Integer>> mapping(int[] source, int[] target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        if (source.length != target.length) return Optional.empty();
        Map<Integer, Integer> forward = new HashMap<>();
        Map<Integer, Integer> reverse = new HashMap<>();
        for (int i = 0; i < source.length; i++) {
            int a = source[i], b = target[i];
            Integer priorTarget = forward.get(a), priorSource = reverse.get(b);
            if (priorTarget != null && priorTarget.intValue() != b) return Optional.empty();
            if (priorSource != null && priorSource.intValue() != a) return Optional.empty();
            forward.put(a, b);
            reverse.put(b, a);
        }
        return Optional.of(Map.copyOf(forward));
    }

    public static boolean byBidirectionalMaps(int[] source, int[] target) {
        return mapping(source, target).isPresent();
    }

    /** Partner symbols have exactly the same previous occurrence position. */
    public static boolean byPreviousPositions(int[] source, int[] target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        if (source.length != target.length) return false;
        Map<Integer, Integer> left = new HashMap<>(), right = new HashMap<>();
        for (int i = 0; i < source.length; i++) {
            int a = source[i], b = target[i];
            if (!Objects.equals(left.get(a), right.get(b))) return false;
            left.put(a, i);
            right.put(b, i);
        }
        return true;
    }

    /** First new symbol gets 0, the next gets 1. The output is detached. */
    public static int[] canonicalPattern(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Map<Integer, Integer> names = new HashMap<>();
        int[] out = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            Integer name = names.get(tokens[i]);
            if (name == null) { name = names.size(); names.put(tokens[i], name); }
            out[i] = name;
        }
        return out;
    }

    /** Java char values are symbols here, including individual surrogates. */
    public static boolean byUtf16Units(String source, String target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        return byBidirectionalMaps(source.chars().toArray(), target.chars().toArray());
    }

    /** Decodes surrogate pairs; unpaired surrogates remain integer symbols. */
    public static boolean byDecodedCodePoints(String source, String target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        return byBidirectionalMaps(source.codePoints().toArray(), target.codePoints().toArray());
    }
}
