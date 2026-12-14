package atlas.lifoops;

/** Prints the lesson's script step by step, its counts, the reachable orders and the official examples. */
public final class LifoDemo {
    private LifoDemo() {
    }

    /** The lesson script: pushes with two peeks, a pop that empties the stack, and a peek at nothing. */
    public static String lesson() {
        return "push 2 push 7 peek push 5 pop peek pop pop peek push 9 pop pop";
    }

    public static void main(String[] args) {
        LifoStack stack = new LifoStack();
        String[] tokens = lesson().trim().split("\\s+");
        System.out.println("chain stack, three calls only");
        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            if (token.equals("push")) {
                int value = Integer.parseInt(tokens[++i]);
                stack.push(value);
                System.out.println("push " + value + "  contents " + stack.contents());
            } else if (token.equals("pop")) {
                String answer = stack.size() == 0 ? "none" : Integer.toString(stack.pop());
                System.out.println("pop  " + answer + "  contents " + stack.contents());
            } else {
                String answer = stack.size() == 0 ? "none" : Integer.toString(stack.peek());
                System.out.println("peek " + answer + "  contents " + stack.contents());
            }
        }
        System.out.println("answers " + StackScript.printable(StackScript.answers(lesson(), new LifoStack())));
        System.out.println("writes " + stack.writes() + " reads " + stack.reads() + " size " + stack.size());

        LifoStack reversal = new LifoStack();
        StringBuilder pushed = new StringBuilder();
        for (int value = 1; value <= 5; value++) {
            reversal.push(value);
            pushed.append(pushed.length() == 0 ? "" : " ").append(value);
        }
        StringBuilder popped = new StringBuilder();
        while (reversal.size() > 0) {
            popped.append(popped.length() == 0 ? "" : " ").append(reversal.pop());
        }
        System.out.println("reversal pushed " + pushed + " popped " + popped);

        System.out.println("order 2 4 3 1 reachable " + StackOrder.reachable(4, new int[] {2, 4, 3, 1}));
        System.out.println("order 3 1 2 4 reachable " + StackOrder.reachable(4, new int[] {3, 1, 2, 4}));
        System.out.println("reachable orders of four " + StackOrder.reachableCount(4) + " of 24");
        System.out.println("reachable orders of five " + StackOrder.reachableCount(5) + " of 120");
        System.out.println("reachable orders of six " + StackOrder.reachableCount(6) + " of 720");

        System.out.println("2390 \"leet**cod*e\" gives \"" + Q2390.removeStars("leet**cod*e") + "\"");
        System.out.println("2390 \"erase*****\" gives \"" + Q2390.removeStars("erase*****") + "\"");
        System.out.println("1544 \"leEeetcode\" gives \"" + Q1544.makeGood("leEeetcode") + "\"");
        System.out.println("1544 \"abBAcC\" gives \"" + Q1544.makeGood("abBAcC") + "\"");
        System.out.println("1544 \"s\" gives \"" + Q1544.makeGood("s") + "\"");
    }
}
