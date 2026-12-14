class Solution {
    public int compress(char[] chars) {
        int read = 0;
        int write = 0;
        while (read < chars.length) {
            char value = chars[read];
            int end = read + 1;
            while (end < chars.length && chars[end] == value) end++;
            int count = end - read;
            read = end;
            chars[write++] = value;
            if (count > 1) {
                int divisor = 1;
                while (count / divisor >= 10) divisor *= 10;
                for (; divisor > 0; divisor /= 10)
                    chars[write++] = (char) ('0' + count / divisor % 10);
            }
        }
        return write;
    }
}
