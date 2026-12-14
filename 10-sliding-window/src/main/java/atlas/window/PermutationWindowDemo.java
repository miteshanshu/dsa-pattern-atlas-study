package atlas.window;

public final class PermutationWindowDemo {
    private PermutationWindowDemo() {}
    public static void main(String[] args) {
        String pattern = "aab";
        String text = "caaabac";
        System.out.println("pattern=" + pattern + ", text=" + text);
        System.out.println("contains=" + PermutationWindow.contains(pattern, text));
        System.out.println("firstStart=" + PermutationWindow.firstStart(pattern, text));
        for (var row : PermutationWindow.trace(pattern, text, 10)) System.out.println(row);
    }
}
