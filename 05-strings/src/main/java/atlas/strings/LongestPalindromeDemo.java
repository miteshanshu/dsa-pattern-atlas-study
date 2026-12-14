package atlas.strings;

public final class LongestPalindromeDemo {
    public static void main(String[] args) {
        for (String text : new String[]{"babad", "cbbd", "abacaba", ""}) {
            var range = LongestPalindromes.manacherUnits(text);
            System.out.println(range + " => " + range.slice(text));
        }
    }
}
