class Solution {
    public int lengthOfLastWord(String s) {
        int current = 0;
        int last = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') current = 0;
            else {
                current++;
                last = current;
            }
        }
        return last;
    }
}
