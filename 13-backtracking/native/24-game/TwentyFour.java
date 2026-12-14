import java.util.ArrayList;
import java.util.List;

/** 24 Game (LeetCode 679), standalone: combine two numbers at a time until one value is left. */
public final class TwentyFour {
    static final double EPSILON = 1e-6;

    public static boolean judgePoint24(int[] cards) {
        List<Double> values = new ArrayList<>(4);
        for (int card : cards) values.add((double) card);
        return reachable(values);
    }

    static boolean reachable(List<Double> values) {
        if (values.size() == 1) return Math.abs(values.get(0) - 24.0) < EPSILON;
        for (int one = 0; one < values.size(); one++) {
            for (int other = one + 1; other < values.size(); other++) {
                List<Double> rest = new ArrayList<>(values.size() - 1);
                for (int index = 0; index < values.size(); index++) {
                    if (index != one && index != other) rest.add(values.get(index));
                }
                double first = values.get(one);
                double second = values.get(other);
                double[] candidates = {first + second, first - second, second - first, first * second,
                    second == 0 ? Double.NaN : first / second, first == 0 ? Double.NaN : second / first};
                for (double candidate : candidates) {
                    rest.add(candidate);
                    if (reachable(rest)) return true;
                    rest.remove(rest.size() - 1);
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("4,1,8,7 -> " + judgePoint24(new int[] {4, 1, 8, 7}));
        System.out.println("1,2,1,2 -> " + judgePoint24(new int[] {1, 2, 1, 2}));
    }
}
