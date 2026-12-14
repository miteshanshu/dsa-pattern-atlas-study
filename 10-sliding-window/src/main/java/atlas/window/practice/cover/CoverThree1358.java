package atlas.window.practice.cover;

public class CoverThree1358 {
    public int numberOfSubstrings(String s) {
        int[] counts = new int[3];
        int formed = 0, left = 0, total = 0;
        for (int right = 0; right < s.length(); right++) {
            if (counts[s.charAt(right) - 'a']++ == 0) formed++;
            while (formed == 3) {
                if (--counts[s.charAt(left++) - 'a'] == 0) formed--;
            }
            total += left;
        }
        return total;
    }
}
