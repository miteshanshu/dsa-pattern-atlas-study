package atlas.hashing.nativeadapters;

import java.util.Objects;

public class XorDecode1720 {
    public int[] decode(int[] encoded, int first) {
        Objects.requireNonNull(encoded, "encoded");
        if (first < 0) throw new IllegalArgumentException("first must be nonnegative");
        for (int value : encoded) {
            if (value < 0) throw new IllegalArgumentException("encoded values must be nonnegative");
        }
        int[] decoded = new int[Math.addExact(encoded.length, 1)];
        decoded[0] = first;
        for (int i = 0; i < encoded.length; i++) decoded[i + 1] = decoded[i] ^ encoded[i];
        return decoded;
    }
}
