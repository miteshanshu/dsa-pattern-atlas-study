/**
 * Maximum Nesting Depth of the Parentheses (LeetCode 1614), standalone: one counter for the brackets open
 * right now, one for the deepest value it reached. Any other character is ignored.
 */
public final class DepthCount {
    private DepthCount() { }

    public static int maxDepth(String text) {
        int open = 0;
        int deepest = 0;
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (letter == '(') {
                open++;
                deepest = Math.max(deepest, open);
            } else if (letter == ')') {
                open--;
            }
        }
        return deepest;
    }

    public static void main(String[] args) {
        System.out.println(maxDepth("(1+(2*3)+((8)/4))+1"));
        System.out.println(maxDepth("(1)+((2))+(((3)))"));
        System.out.println(maxDepth("1+2"));
    }
}
