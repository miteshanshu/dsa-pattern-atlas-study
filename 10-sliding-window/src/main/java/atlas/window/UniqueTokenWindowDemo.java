package atlas.window;

import java.util.Arrays;

public final class UniqueTokenWindowDemo {
    private UniqueTokenWindowDemo() { }
    public static void main(String[] args) {
        int[] tokens = {9, 4, 6, 4, 9, 7, 6, 8};
        System.out.println("tokens = " + Arrays.toString(tokens));
        System.out.println("quadratic = " + UniqueTokenWindow.quadratic(tokens));
        System.out.println("set = " + UniqueTokenWindow.bySet(tokens));
        System.out.println("last seen = " + UniqueTokenWindow.byLastSeen(tokens));
        for (var row : UniqueTokenWindow.trace(tokens, 20)) System.out.println(row);
        String text = "a\uD83D\uDE42b\uD83D\uDE42c";
        var range = UniqueTokenWindow.codePoints(text);
        System.out.println("scalar witness = " + range);
        System.out.println("selected = " + text.substring(range.utf16().start(), range.utf16().end()));
    }
}
