package atlas.atrecstack;

/** Prints the lesson reversal, its counts, and the two practice problems. */
public final class ReverseDemo {
    private ReverseDemo() {}

    public static void main(String[] args) {
        RecursiveStack stack = new RecursiveStack();
        for (int v : new int[]{1, 2, 3}) {
            stack.push(v);
        }
        System.out.println("lesson push 1, push 2, push 3, then reverse");
        System.out.println("before  top " + stack.peek() + " top first " + stack.snapshot());
        stack.reverse();
        System.out.println("after   top " + stack.peek() + " top first " + stack.snapshot());
        System.out.println("counts  " + stack.stats());
        System.out.println("3174    first \"" + Q3174.clearDigits("cb34") + "\"");
        System.out.println("3174    second \"" + Q3174.clearDigits("a1b2") + "\"");
        System.out.println("1910    first \"" + Q1910.removeOccurrences("daabcbaabcbc", "abc") + "\"");
        System.out.println("1910    second \"" + Q1910.removeOccurrences("axxxxyyyyb", "xy") + "\"");
    }
}
