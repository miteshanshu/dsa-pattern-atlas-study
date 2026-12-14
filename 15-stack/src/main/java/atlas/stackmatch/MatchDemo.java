package atlas.stackmatch;

/** Prints the matching pass on a balanced string and on the three ways it fails, then the official examples. */
public final class MatchDemo {
    private MatchDemo() {
    }

    public static String lesson() {
        return "([{}])()";
    }

    public static void main(String[] args) {
        String[] cases = {lesson(), "([)]", "(()", ")"};
        for (String s : cases) {
            MatchResult result = Matcher.match(s);
            System.out.println(s + "  verdict " + result.verdict() + "  at " + result.index()
                    + "  unmatched " + result.unmatched() + "  depth " + result.maxDepth()
                    + "  pushes " + result.pushes() + "  pops " + result.pops()
                    + "  pairs " + result.pairText());
        }
        System.out.println("depth of ((())) " + Matcher.depth("((()))") + " of ()()() " + Matcher.depth("()()()"));
        System.out.println("856 \"()\" gives " + Q856.scoreOfParentheses("()")
                + ", \"(())\" gives " + Q856.scoreOfParentheses("(())")
                + ", \"()()\" gives " + Q856.scoreOfParentheses("()()")
                + ", \"(()(()))\" gives " + Q856.scoreOfParentheses("(()(()))"));
        System.out.println("678 \"()\" gives " + Q678.checkValidString("()")
                + ", \"(*)\" gives " + Q678.checkValidString("(*)")
                + ", \"(*))\" gives " + Q678.checkValidString("(*))")
                + ", \"(\" gives " + Q678.checkValidString("("));
    }
}
