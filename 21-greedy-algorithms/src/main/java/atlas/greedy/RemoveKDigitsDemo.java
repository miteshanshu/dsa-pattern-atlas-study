package atlas.greedy;

import java.util.Random;

/** Prints the cases the remove-k-digits row's ledger records. */
public final class RemoveKDigitsDemo {

    private RemoveKDigitsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        String lesson = "1432219";
        System.out.println("lesson " + RemoveKDigits.remove(lesson, 3) + " window " + RemoveKDigits.removeByWindow(lesson, 3)
                + " brute " + RemoveKDigits.brute(lesson, 3));

        System.out.println("leading zero " + RemoveKDigits.remove("10200", 1) + " window " + RemoveKDigits.removeByWindow("10200", 1));
        System.out.println("everything gone " + RemoveKDigits.remove("10", 2) + " window " + RemoveKDigits.removeByWindow("10", 2));
        System.out.println("equal digits " + RemoveKDigits.remove("112", 1) + " window " + RemoveKDigits.removeByWindow("112", 1));
        System.out.println("rising digits " + RemoveKDigits.remove("12345", 2) + " window " + RemoveKDigits.removeByWindow("12345", 2));
        System.out.println("one digit left " + RemoveKDigits.remove("9", 0));

        Random random = new Random(2118);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int length = random.nextInt(7) + 2;
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append((char) ('0' + random.nextInt(5)));
            }
            String num = text.toString();
            int k = random.nextInt(length);
            if (RemoveKDigits.remove(num, k).equals(RemoveKDigits.brute(num, k))
                    && RemoveKDigits.removeByWindow(num, k).equals(RemoveKDigits.remove(num, k))) {
                agreed++;
            }
        }
        System.out.println("two hundred numbers agree " + agreed);

        StringBuilder longNumber = new StringBuilder();
        for (int i = 0; i < 100; i++) {
            longNumber.append((char) ('0' + (i * 7 + 3) % 10));
        }
        String kept = RemoveKDigits.remove(longNumber.toString(), 40);
        System.out.println("a hundred digits keep " + kept.length() + " and start with " + kept.charAt(0));

        System.out.println("q402 lesson " + Q402.removeKdigits(lesson, 3) + " brute " + Q402.brute(lesson, 3));
        System.out.println("q1081 first " + Q1081.smallestSubsequence("bcabc") + " second "
                + Q1081.smallestSubsequence("cbacdcbc") + " brute " + Q1081.brute("cbacdcbc"));
        System.out.println("q1047 first " + Q1047.removeDuplicates("abbaca") + " second "
                + Q1047.removeDuplicates("azxxzy") + " brute " + Q1047.brute("abbaca"));
    }
}
