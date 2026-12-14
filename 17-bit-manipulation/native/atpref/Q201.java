package atlas.atpref;

/** 201. Bitwise AND of Numbers Range. */
public final class Q201 {

    private Q201() {
    }

    public static int rangeBitwiseAnd(int left, int right) {
        if (left < 0 || right < 0 || left > right) {
            throw new IllegalArgumentException("bad range " + left + " " + right);
        }
        int a = left;
        int b = right;
        int shifts = 0;
        while (a != b) {
            a >>>= 1;
            b >>>= 1;
            shifts++;
        }
        return a << shifts;
    }
}
