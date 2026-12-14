class Solution {
    public String longestCommonPrefix(String[] strs) {
        for (int column = 0; column < strs[0].length(); column++) {
            char expected = strs[0].charAt(column);
            for (int row = 1; row < strs.length; row++) {
                if (column == strs[row].length() || strs[row].charAt(column) != expected)
                    return strs[0].substring(0, column);
            }
        }
        return strs[0];
    }
}
