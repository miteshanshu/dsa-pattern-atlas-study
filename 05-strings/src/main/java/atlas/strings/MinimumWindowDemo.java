package atlas.strings;

public final class MinimumWindowDemo {
    private MinimumWindowDemo() { }
    public static void main(String[] args) {
        System.out.println(MinimumWindows.minimumSubstring("ADOBECODEBANC", "ABC"));
        System.out.println(MinimumWindows.byDeficitMap("AAABBC", "AABC").orElseThrow());
        System.out.println(MinimumWindows.byDeficitMap("a", "aa").isEmpty());
        System.out.println(MinimumWindows.covers("aab", "aa"));
    }
}
