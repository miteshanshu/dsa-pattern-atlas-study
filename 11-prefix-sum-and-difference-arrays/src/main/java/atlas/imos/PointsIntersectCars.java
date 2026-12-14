package atlas.imos;

/** Standalone solution: count integer points covered by at least one car, from one Imos sweep over the line. */
public final class PointsIntersectCars {
    public int numberOfPoints(int[][] nums) {
        int maxEnd = 0;
        for (int[] car : nums) maxEnd = Math.max(maxEnd, car[1]);
        int[] diff = new int[maxEnd + 2];
        for (int[] car : nums) {
            diff[car[0]]++;
            diff[car[1] + 1]--;
        }
        int points = 0, run = 0;
        for (int i = 1; i <= maxEnd; i++) {
            run += diff[i];
            if (run > 0) points++;
        }
        return points;
    }
}
