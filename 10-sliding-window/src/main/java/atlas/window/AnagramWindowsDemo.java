package atlas.window;

public final class AnagramWindowsDemo {
    private AnagramWindowsDemo() {}

    public static void main(String[] args) {
        System.out.println(AnagramWindows.count("forxxorfxdofr", "for"));
        System.out.println(AnagramWindows.starts("aabaabaa", "aaba"));
        System.out.println(AnagramWindows.starts("abab", "ab"));
        System.out.println(AnagramWindows.starts("aaab", "ab"));
        System.out.println(AnagramWindows.starts("", "a"));
    }
}
