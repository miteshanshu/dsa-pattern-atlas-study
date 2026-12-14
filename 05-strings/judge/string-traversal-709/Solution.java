class Solution {
    public String toLowerCase(String s) {
        char[] output = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            char value = s.charAt(i);
            output[i] = value >= 'A' && value <= 'Z'
                    ? (char) (value + ('a' - 'A')) : value;
        }
        return new String(output);
    }
}
