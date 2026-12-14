package atlas.atkdigits;

/** Prints the lesson number on both routes, the zero and empty cases and the official examples of both problems. */
public final class RemoveKDigitsDemo {
    private RemoveKDigitsDemo() {
    }

    public static void main(String[] args) {
        String lesson = "1432219";
        System.out.println("lesson " + lesson + " k 3");
        System.out.println("brute  keeps " + RemoveKDigits.brute(lesson, 3).text());
        KResult stack = RemoveKDigits.stack(lesson, 3);
        System.out.println("stack  keeps " + stack.text() + " removals " + stack.removals() + " pushes " + stack.pushes()
                + " pops " + stack.pops() + " waiting " + stack.waiting() + " reads " + stack.reads());
        System.out.println("zeros " + RemoveKDigits.stack("10200", 1).text());
        System.out.println("all   " + RemoveKDigits.stack("10", 2).text());
        System.out.println("2030 first gives " + Q2030.smallestSubsequence("leet", 3, 'e', 1)
                + ", second gives " + Q2030.smallestSubsequence("leetcode", 4, 'e', 2));
        System.out.println("738 first gives " + Q738.monotoneIncreasingDigits(10)
                + ", second gives " + Q738.monotoneIncreasingDigits(1234)
                + ", third gives " + Q738.monotoneIncreasingDigits(332));
    }
}
