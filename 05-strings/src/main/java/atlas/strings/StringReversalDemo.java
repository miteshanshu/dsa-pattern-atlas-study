package atlas.strings;

import java.util.Arrays;

public final class StringReversalDemo {
    private StringReversalDemo() { }
    public static void main(String[] args) {
        char[] letters = {'h', 'e', 'l', 'l', 'o'};
        StringReversal.reverseUnitsInPlace(letters);
        System.out.println(Arrays.toString(letters));
        String text = "A\uD83D\uDE00B";
        System.out.println(StringReversal.reverseCodePoints(text));
        System.out.println(StringReversal.reverseCodePointsWithStack(text));
    }
}
