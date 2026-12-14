package atlas.atpair;

/** 2429. Minimize XOR. */
public final class Q2429 {

    private Q2429() {
    }

    public static int minimizeXor(int num1, int num2) {
        if (num1 < 0 || num2 < 0) {
            throw new IllegalArgumentException("negative input " + num1 + " " + num2);
        }
        int wanted = Integer.bitCount(num2);
        int result = 0;
        int left = wanted;
        for (int bit = 30; bit >= 0 && left > 0; bit--) {
            if ((num1 & (1 << bit)) != 0) {
                result |= 1 << bit;
                left--;
            }
        }
        for (int bit = 0; bit <= 30 && left > 0; bit++) {
            if ((num1 & (1 << bit)) == 0) {
                result |= 1 << bit;
                left--;
            }
        }
        return result;
    }
}
