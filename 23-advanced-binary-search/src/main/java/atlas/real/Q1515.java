package atlas.real;

/**
 * 1515. Best Position for a Service Centre: the centre that minimises the sum of the distances to every
 * customer, found by narrowing a real interval from both ends.
 */
public final class Q1515 {

    private static final int HALVINGS = 100;

    private Q1515() {
    }

    public static double getMinDistSum(int[][] positions) {
        if (positions == null || positions.length == 0) {
            throw new IllegalArgumentException("at least one customer is needed");
        }
        double lowX = 0.0;
        double highX = 100.0;
        for (int step = 0; step < HALVINGS; step++) {
            double leftX = lowX + (highX - lowX) / 3.0;
            double rightX = highX - (highX - lowX) / 3.0;
            double leftSum = columnSum(positions, leftX);
            double rightSum = columnSum(positions, rightX);
            if (leftSum < rightSum) {
                highX = rightX;
            } else {
                lowX = leftX;
            }
        }
        double middle = (lowX + highX) / 2.0;
        return columnSum(positions, middle);
    }

    private static double columnSum(int[][] positions, double x) {
        double lowY = 0.0;
        double highY = 100.0;
        for (int step = 0; step < HALVINGS; step++) {
            double leftY = lowY + (highY - lowY) / 3.0;
            double rightY = highY - (highY - lowY) / 3.0;
            if (sumOfDistances(positions, x, leftY) < sumOfDistances(positions, x, rightY)) {
                highY = rightY;
            } else {
                lowY = leftY;
            }
        }
        double middleY = (lowY + highY) / 2.0;
        return sumOfDistances(positions, x, middleY);
    }

    private static double sumOfDistances(int[][] positions, double x, double y) {
        double total = 0.0;
        for (int[] p : positions) {
            total += Math.hypot(p[0] - x, p[1] - y);
        }
        return total;
    }
}
