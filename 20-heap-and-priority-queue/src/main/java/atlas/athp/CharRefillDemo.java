package atlas.athp;

import java.util.Arrays;

/** Runs the rearrangement readings and prints what each counted. */
public final class CharRefillDemo {

    private CharRefillDemo() {
    }

    public static void main(String[] args) {
        show("aab", "aab");
        show("aaab", "aaab");
        show("vvvlo", "vvvlo");
        show("single", "a");
        show("three and three", "aaabbb");
        thousand();
        System.out.println("767 aab " + Q767.reorganizeString("aab"));
        System.out.println("767 aaab [" + Q767.reorganizeString("aaab") + "]");
        System.out.println("767 vvvlo " + Q767.reorganizeString("vvvlo"));
        System.out.println("984 first " + Q984.strWithout3a3b(1, 2));
        System.out.println("984 second " + Q984.strWithout3a3b(4, 1));
        System.out.println("984 third " + Q984.strWithout3a3b(0, 3));
    }

    private static void show(String name, String text) {
        CharRefill.Run heap = CharRefill.byHeap(text);
        CharRefill.Run slots = CharRefill.bySlots(text);
        System.out.println(name + " heap [" + heap.text() + "] slots [" + slots.text() + "]"
                + " pops " + heap.pops() + " pushes " + heap.pushes() + " holds " + heap.holds()
                + " rounds " + heap.rounds()
                + " same " + heap.text().equals(slots.text()));
    }

    private static void thousand() {
        StringBuilder text = new StringBuilder();
        int[] counts = new int[26];
        for (int i = 0; i < 1000; i++) {
            counts[i % 26]++;
        }
        for (int c = 0; c < 26; c++) {
            for (int i = 0; i < counts[c]; i++) {
                text.append((char) ('a' + c));
            }
        }
        CharRefill.Run heap = CharRefill.byHeap(text.toString());
        CharRefill.Run slots = CharRefill.bySlots(text.toString());
        System.out.println("thousand heap adjacent " + adjacent(heap.text())
                + " length " + heap.text().length()
                + " pops " + heap.pops() + " pushes " + heap.pushes() + " holds " + heap.holds()
                + " slots adjacent " + adjacent(slots.text())
                + " counts agree " + Arrays.equals(counts(text.toString()), counts(slots.text())));
    }

    private static boolean adjacent(String text) {
        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) == text.charAt(i - 1)) {
                return true;
            }
        }
        return false;
    }

    private static int[] counts(String text) {
        int[] counts = new int[26];
        for (int i = 0; i < text.length(); i++) {
            counts[text.charAt(i) - 'a']++;
        }
        return counts;
    }
}
