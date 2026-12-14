package atlas.strings;

public final class StringRotationDemo {
    private StringRotationDemo() { }
    public static void main(String[] args) {
        System.out.println(StringRotations.byConcatenation("abcde", "cdeab"));
        System.out.println(StringRotations.byVirtualSearch("abcde", "abced"));
        System.out.println(StringRotations.repeatedBlock("abab"));
        System.out.println(StringRotations.repeatedBlock("aba"));
    }
}
