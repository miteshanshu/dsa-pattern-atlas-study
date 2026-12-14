class Solution {
    public int maxDepth(String s) {
        int open = 0;
        int deepest = 0;
        for (int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            if (letter == '(') {
                open++;
                deepest = Math.max(deepest, open);
            } else if (letter == ')') {
                open--;
            }
        }
        return deepest;
    }
}
