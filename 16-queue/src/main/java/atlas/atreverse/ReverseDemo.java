package atlas.atreverse;

/** Prints the stack reversal, the recursive reversal, and the official examples of both problems. */
public final class ReverseDemo {
    private ReverseDemo() {}

    private static RingLine filled() {
        RingLine line = new RingLine(4);
        for (int value = 1; value <= 5; value++) {
            line.enqueue(value);
        }
        return line;
    }

    public static void main(String[] args) {
        RingLine first = filled();
        System.out.println("line    " + first.line());
        StackReversal stack = new StackReversal();
        stack.reverse(first);
        System.out.println("stack   " + first.line() + " | " + first.stats() + " pushes " + stack.pushes() + " pops " + stack.pops());
        RingLine second = filled();
        RecursiveReversal recursion = new RecursiveReversal();
        recursion.reverse(second);
        System.out.println("recurs  " + second.line() + " | " + second.stats() + " deepest " + recursion.deepest());
        Q486 winner = new Q486();
        System.out.println("486     " + winner.predictTheWinner(new int[] {1, 5, 2}) + " " + winner.predictTheWinner(new int[] {1, 5, 233, 7}));
        Q91 ways = new Q91();
        System.out.println("91      " + ways.numDecodings("12") + " " + ways.numDecodings("226") + " " + ways.numDecodings("06"));
    }
}
