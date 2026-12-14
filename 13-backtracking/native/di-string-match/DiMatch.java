import java.util.Arrays;

/** DI String Match (LeetCode 942), standalone: the smallest free value answers an I, the largest a D. */
public final class DiMatch {
    public static int[] diStringMatch(String s) {
        int length = s.length();
        int[] out = new int[length + 1];
        int smallest = 0;
        int largest = length;
        for (int step = 0; step < length; step++) {
            out[step] = s.charAt(step) == 'I' ? smallest++ : largest--;
        }
        out[length] = smallest;
        return out;
    }

    /** True when the arrangement uses 0..n once each and follows every step of s. */
    public static boolean follows(String s, int[] arrangement) {
        if (arrangement.length != s.length() + 1) return false;
        boolean[] seen = new boolean[arrangement.length];
        for (int value : arrangement) {
            if (value < 0 || value >= arrangement.length || seen[value]) return false;
            seen[value] = true;
        }
        for (int step = 0; step < s.length(); step++) {
            if ((arrangement[step] < arrangement[step + 1]) != (s.charAt(step) == 'I')) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        for (String s : new String[] {"IDID", "III", "DDI", "D"}) {
            int[] answer = diStringMatch(s);
            System.out.println(s + " -> " + Arrays.toString(answer) + " follows " + follows(s, answer));
        }
    }
}
