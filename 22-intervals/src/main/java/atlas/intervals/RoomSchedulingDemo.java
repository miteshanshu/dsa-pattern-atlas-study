package atlas.intervals;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

/** Prints the cases the meeting-rooms-two row's ledger records. */
public final class RoomSchedulingDemo {

    private RoomSchedulingDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{0, 30}, {5, 10}, {15, 20}};
        show("lesson", lesson);

        int[][] touching = {{1, 5}, {5, 8}};
        show("touching", touching);

        int[][] apart = {{7, 10}, {2, 4}};
        show("apart", apart);

        int[][] copies = {{1, 3}, {1, 3}, {1, 3}};
        show("copies", copies);

        int[][] nested = {{1, 10}, {2, 4}, {5, 6}};
        show("nested", nested);

        show("empty", new int[0][]);

        System.out.println("q373 first " + Q373.kSmallestPairs(new int[] {1, 7, 11}, new int[] {2, 4, 6}, 3));
        System.out.println("q373 second " + Q373.kSmallestPairs(new int[] {1, 1, 2}, new int[] {1, 2, 3}, 2));
        System.out.println("q502 first " + Q502.findMaximizedCapital(2, 0, new int[] {1, 2, 3}, new int[] {0, 1, 1}));
        System.out.println("q502 second " + Q502.findMaximizedCapital(3, 0, new int[] {1, 2, 3}, new int[] {0, 1, 2}));

        Random random = new Random(2207);
        int agree = 0;
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomCases(random);
            int heap = RoomScheduling.minRooms(cases);
            if (heap == RoomScheduling.minRoomsBySweep(cases) && heap == RoomScheduling.minRoomsByEvents(cases)) {
                agree++;
            }
        }
        System.out.println("two hundred cases agree " + agree);
    }

    private static void show(String name, int[][] intervals) {
        System.out.println(name + " rooms " + RoomScheduling.minRooms(intervals)
                + " sweep " + RoomScheduling.minRoomsBySweep(intervals)
                + " events " + RoomScheduling.minRoomsByEvents(intervals)
                + " closed " + RoomScheduling.minRoomsClosed(intervals)
                + " busiest " + RoomScheduling.busiestMoment(intervals));
    }

    private static int[][] randomCases(Random random) {
        int count = random.nextInt(5);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(10);
            cases[i] = new int[] {start, start + 1 + random.nextInt(3)};
        }
        return cases;
    }
}
