package atlas.atfreq;

import java.util.ArrayList;
import java.util.List;

/** Prints the stream lesson, its counters, and the official examples of both problems. */
public final class StreamDemo {
    private StreamDemo() {}

    private static String answers(String stream) {
        FirstUnique unique = new FirstUnique(2);
        List<String> seen = new ArrayList<>();
        for (int i = 0; i < stream.length(); i++) {
            seen.add(String.valueOf(unique.feed(stream.charAt(i))));
        }
        return String.join(" ", seen);
    }

    public static void main(String[] args) {
        FirstUnique unique = new FirstUnique(2);
        List<String> seen = new ArrayList<>();
        for (char value : "aabcbd".toCharArray()) {
            seen.add(String.valueOf(unique.feed(value)));
        }
        System.out.println("stream  a a b c b d");
        System.out.println("answers " + String.join(" ", seen));
        System.out.println("counts  " + unique.stats());
        System.out.println("oracle  " + answers("aabcbd"));
        Q2351 twice = new Q2351();
        System.out.println("2351    " + twice.repeatedCharacter("abccbaacz") + " " + twice.repeatedCharacter("abcdd"));
        Q2287 copies = new Q2287();
        System.out.println("2287    " + copies.rearrangeCharacters("ilovecodingonleetcode", "code")
                + " " + copies.rearrangeCharacters("abcba", "abc")
                + " " + copies.rearrangeCharacters("abbaccaddaeea", "aaaaa"));
    }
}
