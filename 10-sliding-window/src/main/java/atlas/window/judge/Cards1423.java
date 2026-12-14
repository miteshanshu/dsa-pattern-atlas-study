package atlas.window.judge;

public class Cards1423 {
    public int maxScore(int[] cardPoints, int k) {
        long total = 0;
        for (int value : cardPoints) total += value;
        int leftBehind = cardPoints.length - k;
        if (leftBehind == 0) return Math.toIntExact(total);
        long sum = 0;
        for (int i = 0; i < leftBehind; i++) sum += cardPoints[i];
        long smallest = sum;
        for (int right = leftBehind; right < cardPoints.length; right++) {
            sum -= cardPoints[right - leftBehind];
            sum += cardPoints[right];
            if (sum < smallest) smallest = sum;
        }
        return Math.toIntExact(total - smallest);
    }
}
