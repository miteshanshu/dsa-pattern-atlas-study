class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;
        StringBuilder out = new StringBuilder();
        while (i >= 0 || j >= 0 || carry > 0) {
            int left = i >= 0 ? num1.charAt(i) - '0' : 0;
            int right = j >= 0 ? num2.charAt(j) - '0' : 0;
            int sum = left + right + carry;
            out.append((char) ('0' + sum % 10));
            carry = sum / 10;
            i--;
            j--;
        }
        return out.reverse().toString();
    }
}
