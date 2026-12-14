package atlas.prefixcount;

/** Standalone solution: plates counted by one prefix array, range ends moved inward to the nearest candles. */
public final class PlatesBetweenCandles {
    public int[] platesBetweenCandles(String s, int[][] queries) {
        int n = s.length();
        int[] plates = new int[n + 1];
        int[] leftCandle = new int[n];
        int[] rightCandle = new int[n];
        int last = -1;
        for (int i = 0; i < n; i++) {
            plates[i + 1] = plates[i] + (s.charAt(i) == '*' ? 1 : 0);
            if (s.charAt(i) == '|') last = i;
            leftCandle[i] = last;
        }
        last = -1;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == '|') last = i;
            rightCandle[i] = last;
        }
        int[] answer = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int from = rightCandle[queries[q][0]];
            int to = leftCandle[queries[q][1]];
            if (from != -1 && to != -1 && from < to) answer[q] = plates[to + 1] - plates[from];
        }
        return answer;
    }
}
