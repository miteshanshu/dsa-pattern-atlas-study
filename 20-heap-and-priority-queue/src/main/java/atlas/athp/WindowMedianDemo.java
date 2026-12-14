package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the sliding window readings and prints what each counted. */
public final class WindowMedianDemo {

    private WindowMedianDemo() {
    }

    public static void main(String[] args) {
        run("lesson", new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3);
        run("single window", new int[] {1, 2}, 2);
        run("window of one", new int[] {4, 2, 9}, 1);
        run("duplicates", new int[] {2, 2, 2, 2}, 2);
        thousand();
        System.out.println("480 lesson " + Arrays.toString(
                Q480.medianSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3)));
        System.out.println("480 single " + Arrays.toString(Q480.medianSlidingWindow(new int[] {1, 2}, 2)));
        System.out.println("480 one " + Arrays.toString(Q480.medianSlidingWindow(new int[] {4, 2, 9}, 1)));
        Q1172 plates = new Q1172(2);
        plates.push(1);
        plates.push(2);
        plates.push(3);
        plates.push(4);
        plates.push(5);
        System.out.println("1172 first " + plates.popAtStack(0) + " " + plates.popAtStack(2)
                + " " + plates.pop() + " " + plates.pop() + " " + plates.pop()
                + " " + plates.pop() + " " + plates.pop());
        Q1172 single = new Q1172(1);
        single.push(1);
        single.push(2);
        System.out.println("1172 second " + single.popAtStack(1) + " " + single.pop()
                + " " + single.popAtStack(0));
    }

    private static void run(String name, int[] values, int k) {
        WindowMedian window = new WindowMedian();
        StringBuilder medians = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            window.add(values[i]);
            if (i >= k) {
                window.remove(values[i - k]);
            }
            if (i >= k - 1) {
                if (medians.length() > 0) {
                    medians.append(' ');
                }
                medians.append(window.median());
            }
        }
        System.out.println(name + " medians " + medians
                + " adds " + window.adds() + " removes " + window.removes()
                + " pushes " + window.pushes() + " moves " + window.moves()
                + " skipped " + window.skipped());
    }

    private static void thousand() {
        Random random = new Random(2014);
        int[] values = new int[1000];
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(10000);
        }
        WindowMedian window = new WindowMedian();
        int k = 50;
        boolean agree = true;
        for (int i = 0; i < values.length; i++) {
            window.add(values[i]);
            if (i >= k) {
                window.remove(values[i - k]);
            }
            if (i >= k - 1) {
                int[] slice = Arrays.copyOfRange(values, i - k + 1, i + 1);
                Arrays.sort(slice);
                double expected = k % 2 == 1
                        ? slice[k / 2]
                        : (slice[k / 2 - 1] + slice[k / 2]) / 2.0;
                if (window.median() != expected) {
                    agree = false;
                }
            }
        }
        System.out.println("thousand adds " + window.adds() + " removes " + window.removes()
                + " pushes " + window.pushes() + " moves " + window.moves()
                + " skipped " + window.skipped() + " agree " + agree);
    }
}
