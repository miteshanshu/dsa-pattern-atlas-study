package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the two nearest-point readings and the two bounded heap problems. */
public final class CloseDemo {

    private CloseDemo() {
    }

    public static void main(String[] args) {
        show("lesson", 1, new int[][] {{1, 3}, {-2, 2}, {5, 5}});
        show("two", 2, new int[][] {{1, 3}, {-2, 2}, {5, 5}});
        show("tie", 2, new int[][] {{1, 1}, {-1, 1}, {1, -1}, {0, 5}});
        show("all", 4, new int[][] {{1, 1}, {-1, 1}, {1, -1}, {0, 5}});
        thousand();
        System.out.println("1642 first " + Q1642.furthestBuilding(new int[] {4, 2, 7, 6, 9, 14, 12}, 5, 1));
        System.out.println("1642 second " + Q1642.furthestBuilding(new int[] {4, 12, 2, 7, 3, 18, 20, 3, 19}, 10, 2));
        System.out.println("1642 third " + Q1642.furthestBuilding(new int[] {14, 3, 19, 3}, 17, 0));
        System.out.println("630 first " + Q630.scheduleCourse(new int[][] {{100, 200}, {200, 1300}, {1000, 1250}, {2000, 3200}}));
        System.out.println("630 second " + Q630.scheduleCourse(new int[][] {{1, 2}}));
        System.out.println("630 third " + Q630.scheduleCourse(new int[][] {{3, 2}, {4, 3}}));
    }

    private static void show(String name, int k, int[][] points) {
        KClosest.Run heap = KClosest.byBoundedHeap(points, k);
        KClosest.Run quick = KClosest.byQuickselect(points, k);
        System.out.println(name + " k " + k + " in " + points.length + " points"
                + " heap " + Arrays.toString(heap.indices()) + " " + heap.comparisons() + "/" + heap.swaps()
                + " quick " + Arrays.toString(quick.indices()) + " " + quick.comparisons() + "/" + quick.swaps());
    }

    private static void thousand() {
        int[][] points = new int[1000][2];
        Random random = new Random(2010);
        for (int[] point : points) {
            point[0] = random.nextInt(2001) - 1000;
            point[1] = random.nextInt(2001) - 1000;
        }
        KClosest.Run heap = KClosest.byBoundedHeap(points, 10);
        KClosest.Run quick = KClosest.byQuickselect(points, 10);
        System.out.println("thousand k10 heap " + Arrays.toString(heap.indices()) + " " + heap.comparisons() + "/" + heap.swaps()
                + " quick " + Arrays.toString(quick.indices()) + " " + quick.comparisons() + "/" + quick.swaps());
    }
}
