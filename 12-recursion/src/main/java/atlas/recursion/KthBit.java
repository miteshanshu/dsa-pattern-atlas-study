package atlas.recursion;

/** Standalone solution: the middle bit is 1, the left half is the previous string, and the right half is its reverse with every bit flipped. */
public final class KthBit {
    public char findKthBit(int n, int k) {
        if (n == 1) return '0';
        int length = (1 << n) - 1;
        int middle = 1 << (n - 1);
        if (k == middle) return '1';
        if (k < middle) return findKthBit(n - 1, k);
        return findKthBit(n - 1, length - k + 1) == '0' ? '1' : '0';
    }
}
