package atlas.twopointers.adapters.forward;

public final class Compress443 {
    public int compress(char[] chars) {
        int read = 0, write = 0;
        while (read < chars.length) {
            int start = read;
            char value = chars[read];
            while (read < chars.length && chars[read] == value) read++;
            chars[write++] = value;
            int count = read - start;
            if (count > 1) {
                int begin = write;
                while (count > 0) {
                    chars[write++] = (char) ('0' + count % 10);
                    count /= 10;
                }
                for (int left = begin, right = write - 1; left < right; left++, right--) {
                    char old = chars[left]; chars[left] = chars[right]; chars[right] = old;
                }
            }
        }
        return write;
    }
}
