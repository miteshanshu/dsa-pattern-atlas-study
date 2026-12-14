import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> splitIntoFibonacci(String num) {
        List<Integer> pieces = new ArrayList<>();
        return extend(num, 0, pieces) ? pieces : new ArrayList<>();
    }

    private boolean extend(String num, int from, List<Integer> pieces) {
        if (from == num.length()) {
            return pieces.size() >= 3;
        }
        if (pieces.size() < 2) {
            for (int end = from + 1; end <= num.length() && end - from <= 10; end++) {
                if (num.charAt(from) == '0' && end > from + 1) {
                    break;
                }
                long value = Long.parseLong(num.substring(from, end));
                if (value > Integer.MAX_VALUE) {
                    break;
                }
                pieces.add((int) value);
                if (extend(num, end, pieces)) {
                    return true;
                }
                pieces.remove(pieces.size() - 1);
            }
            return false;
        }
        long wanted = (long) pieces.get(pieces.size() - 1) + pieces.get(pieces.size() - 2);
        if (wanted > Integer.MAX_VALUE) {
            return false;
        }
        String text = Long.toString(wanted);
        if (!num.startsWith(text, from)) {
            return false;
        }
        pieces.add((int) wanted);
        if (extend(num, from + text.length(), pieces)) {
            return true;
        }
        pieces.remove(pieces.size() - 1);
        return false;
    }
}
