package atlas.prefixxor;

import java.util.Objects;

/** Standalone solution: the XOR of the n values start, start + 2, start + 4, and so on, accumulated in one walk. */
public final class XorOperation {
    public int xorOperation(int n, int start) {
        int xor = 0;
        for (int i = 0; i < n; i++) xor ^= start + 2 * i;
        return xor;
    }
}
