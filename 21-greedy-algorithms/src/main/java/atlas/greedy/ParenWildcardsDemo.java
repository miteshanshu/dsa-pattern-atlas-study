package atlas.greedy;

import java.util.Random;

/** Prints the cases the valid-parenthesis-wildcards row's ledger records. */
public final class ParenWildcardsDemo {

    private ParenWildcardsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        String lesson = "(*)";
        System.out.println("lesson " + lesson + " range " + ParenWildcards.checkValid(lesson) + " reachable "
                + ParenWildcards.checkValidReachable(lesson) + " brute " + ParenWildcards.checkValidBrute(lesson));

        String asClose = "(*))";
        System.out.println("star as close " + asClose + " range " + ParenWildcards.checkValid(asClose) + " brute "
                + ParenWildcards.checkValidBrute(asClose));

        String asOpen = "(*";
        System.out.println("star as open " + asOpen + " range " + ParenWildcards.checkValid(asOpen) + " brute "
                + ParenWildcards.checkValidBrute(asOpen));

        String closeFirst = ")";
        System.out.println("close first " + closeFirst + " range " + ParenWildcards.checkValid(closeFirst) + " brute "
                + ParenWildcards.checkValidBrute(closeFirst));

        String neverClosed = "((*";
        System.out.println("open never closed " + neverClosed + " range " + ParenWildcards.checkValid(neverClosed) + " brute "
                + ParenWildcards.checkValidBrute(neverClosed));

        String onlyStars = "**";
        System.out.println("only stars " + onlyStars + " range " + ParenWildcards.checkValid(onlyStars) + " brute "
                + ParenWildcards.checkValidBrute(onlyStars));

        Random random = new Random(2119);
        int agreed = 0;
        int passesAgreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int length = 1 + random.nextInt(8);
            StringBuilder built = new StringBuilder();
            for (int i = 0; i < length; i++) {
                built.append("()*".charAt(random.nextInt(3)));
            }
            String s = built.toString();
            boolean range = ParenWildcards.checkValid(s);
            if (range == ParenWildcards.checkValidBrute(s)) {
                agreed++;
            }
            if (range == ParenWildcards.checkValidTwoPass(s)) {
                passesAgreed++;
            }
        }
        System.out.println("two hundred strings agree " + agreed);
        System.out.println("two passes agree " + passesAgreed);

        System.out.println("q678 examples " + Q678.checkValid("()") + " " + Q678.checkValid("(*)") + " "
                + Q678.checkValid("(*))") + " " + Q678.checkValid("("));

        String first = "lee(t(c)o)de)";
        String second = "a)b(c)d";
        String third = "))((";
        System.out.println("q1249 first " + Q1249.minRemoveToMakeValid(first) + " removals " + Q1249.removals(first));
        System.out.println("q1249 second " + Q1249.minRemoveToMakeValid(second) + " removals " + Q1249.removals(second));
        System.out.println("q1249 third " + Q1249.minRemoveToMakeValid(third) + " removals " + Q1249.removals(third));
        System.out.println("q1249 fewest by search " + Q1249.bruteMinimal(first).size());

        System.out.println("q32 first " + Q32.longestValidParentheses("(()") + " brute " + Q32.brute("(()"));
        System.out.println("q32 second " + Q32.longestValidParentheses(")()())") + " brute " + Q32.brute(")()())"));
        System.out.println("q32 third " + Q32.longestValidParentheses("") + " brute " + Q32.brute(""));
    }
}
