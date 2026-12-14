/**
 * Minimum Add to Make Parentheses Valid (LeetCode 921), standalone: close a bracket only when one is open;
 * otherwise the bracket is one that has to be added. Whatever stays open at the end also has to be added.
 */
public final class MissingBrackets {
    private MissingBrackets() { }

    public static int minAdd(String text) {
        int open = 0;
        int missing = 0;
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (letter == '(') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                missing++;
            }
        }
        return missing + open;
    }

    public static void main(String[] args) {
        System.out.println(minAdd("())"));
        System.out.println(minAdd("((("));
        System.out.println(minAdd("()))(("));
    }
}
