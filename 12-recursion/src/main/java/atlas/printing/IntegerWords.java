package atlas.printing;

/** Standalone solution: the words of the leading group are written first, then the unit name, then the call on the remainder, so the output comes out from the largest group to the smallest. */
public final class IntegerWords {
    private static final String[] SMALL = {"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    private static final int[] UNIT = {1_000_000_000, 1_000_000, 1_000};
    private static final String[] UNIT_NAME = {"Billion", "Million", "Thousand"};

    public String numberToWords(int num) {
        if (num == 0) return SMALL[0];
        return words(num);
    }

    private String words(int n) {
        if (n == 0) return "";
        if (n < 20) return SMALL[n];
        if (n < 100) return join(TENS[n / 10], words(n % 10));
        if (n < 1000) return join(SMALL[n / 100] + " Hundred", words(n % 100));
        for (int i = 0; i < UNIT.length; i++) {
            if (n >= UNIT[i]) return join(words(n / UNIT[i]) + " " + UNIT_NAME[i], words(n % UNIT[i]));
        }
        throw new AssertionError("unreachable");
    }

    private static String join(String head, String rest) {
        return rest.isEmpty() ? head : head + " " + rest;
    }
}
