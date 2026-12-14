package atlas.addtwo;

/** The reference: adds two digit arrays least significant digit first, with nothing but an array. */
public final class AddOracle {
    private AddOracle() {
    }

    public static int[] add(int[] a, int[] b) {
        int width = Math.max(a.length, b.length) + 1;
        int[] answer = new int[width];
        int carry = 0;
        for (int i = 0; i < width; i++) {
            int sum = carry;
            if (i < a.length) {
                sum += a[i];
            }
            if (i < b.length) {
                sum += b[i];
            }
            answer[i] = sum % 10;
            carry = sum / 10;
        }
        int used = width;
        while (used > 1 && answer[used - 1] == 0) {
            used--;
        }
        int[] trimmed = new int[used];
        System.arraycopy(answer, 0, trimmed, 0, used);
        return trimmed;
    }

    public static String text(int[] digits) {
        StringBuilder out = new StringBuilder();
        for (int digit : digits) {
            out.append(digit);
        }
        return out.toString();
    }
}
