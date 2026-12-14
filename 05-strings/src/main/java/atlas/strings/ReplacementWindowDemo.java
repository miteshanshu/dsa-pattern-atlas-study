package atlas.strings;

public final class ReplacementWindowDemo {
    private ReplacementWindowDemo() { }
    public static void main(String[] args) {
        System.out.println(ReplacementWindows.exactRange("AABABBA", 1));
        System.out.println(ReplacementWindows.historicalLength("ABAB", 2));
        System.out.println(ReplacementWindows.exactRange("ABAA", 0));
    }
}
