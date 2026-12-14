package atlas.greedy;

import java.util.Arrays;

/** LeetCode 2037. Minimum Number of Moves to Seat Everyone. */
public final class Q2037 {

    private Q2037() {
    }

    /**
     * Returns the fewest moves that seat every student.
     *
     * @param seats where the seats are
     * @param students where the students start
     * @return the total distance every student has to move
     */
    public static int minMovesToSeat(int[] seats, int[] students) {
        int[] sortedSeats = seats.clone();
        int[] sortedStudents = students.clone();
        Arrays.sort(sortedSeats);
        Arrays.sort(sortedStudents);
        int moves = 0;
        for (int i = 0; i < sortedSeats.length; i++) {
            moves += Math.abs(sortedSeats[i] - sortedStudents[i]);
        }
        return moves;
    }
}
