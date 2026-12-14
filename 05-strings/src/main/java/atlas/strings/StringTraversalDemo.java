package atlas.strings;

public final class StringTraversalDemo {
    private StringTraversalDemo() { }

    public static void main(String[] args) {
        String text = "A\uD83D\uDE00A";
        System.out.println(StringTraversal.countCodeUnit(text, 'A'));
        System.out.println(StringTraversal.countCodePoint(text, 0x1F600));
        System.out.println(StringTraversal.lowerAscii("Hello!"));
        System.out.println(StringTraversal.lastWordLengthAscii("  fly to moon  "));
    }
}
