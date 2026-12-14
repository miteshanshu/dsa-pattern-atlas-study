package atlas.recursion;

/** Standalone solution: the answer for n is the run-length encoding of the answer for n - 1, with "1" as the base case. */
public final class CountAndSay {
    public String countAndSay(int n) {
        if (n == 1) return "1";
        String previous = countAndSay(n - 1);
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < previous.length()) {
            int j = i;
            while (j < previous.length() && previous.charAt(j) == previous.charAt(i)) j++;
            out.append(j - i).append(previous.charAt(i));
            i = j;
        }
        return out.toString();
    }
}
