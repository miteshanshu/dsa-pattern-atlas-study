package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the median readings and prints what each counted. */
public final class MedianDemo {

    private MedianDemo() {
    }

    public static void main(String[] args) {
        show("ascending", new int[] {1, 2, 3, 4, 5});
        show("descending", new int[] {5, 4, 3, 2, 1});
        show("single", new int[] {7});
        show("duplicates", new int[] {2, 2, 2});
        thousand();
        Q295 finder = new Q295();
        finder.addNum(1);
        finder.addNum(2);
        finder.addNum(3);
        finder.addNum(4);
        finder.addNum(5);
        System.out.println("295 last " + finder.findMedian());
        Q295 pair = new Q295();
        pair.addNum(2);
        pair.addNum(3);
        System.out.println("295 pair " + pair.findMedian());
        System.out.println("1882 first " + Arrays.toString(
                Q1882.assignTasks(new int[] {3, 3, 2}, new int[] {1, 2, 3, 2, 1, 2})));
        System.out.println("1882 second " + Arrays.toString(
                Q1882.assignTasks(new int[] {5, 1, 4, 3, 2}, new int[] {2, 1, 2, 4, 5, 2, 1})));
        System.out.println("1882 single " + Arrays.toString(
                Q1882.assignTasks(new int[] {1}, new int[] {4, 1})));
    }

    private static void show(String name, int[] values) {
        MedianStream heaps = new MedianStream();
        MedianStream.Sorted sorted = new MedianStream.Sorted();
        StringBuilder medians = new StringBuilder();
        for (int value : values) {
            heaps.add(value);
            sorted.add(value);
            if (medians.length() > 0) {
                medians.append(' ');
            }
            medians.append(heaps.median());
        }
        System.out.println(name + " medians " + medians
                + " adds " + heaps.adds() + " pushes " + heaps.pushes() + " moves " + heaps.moves()
                + " shifts " + sorted.shifts()
                + " agree " + (heaps.median() == sorted.median()));
    }

    private static void thousand() {
        Random random = new Random(2013);
        MedianStream heaps = new MedianStream();
        MedianStream.Sorted sorted = new MedianStream.Sorted();
        boolean agree = true;
        for (int i = 0; i < 1000; i++) {
            int value = random.nextInt(10000);
            heaps.add(value);
            sorted.add(value);
            if (heaps.median() != sorted.median()) {
                agree = false;
            }
        }
        System.out.println("thousand pushes " + heaps.pushes() + " moves " + heaps.moves()
                + " shifts " + sorted.shifts() + " agree " + agree);
    }
}
