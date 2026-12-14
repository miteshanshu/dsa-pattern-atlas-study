package atlas.sortlist;

import java.util.Arrays;

/** LeetCode 2037. Minimum Number of Moves to Seat Everyone. */
public final class SeatMoves2037 {
    public int minMovesToSeat(int[] seats, int[] students) {
        int[] sortedSeats = Arrays.copyOf(seats, seats.length);
        int[] sortedStudents = Arrays.copyOf(students, students.length);
        Arrays.sort(sortedSeats);
        Arrays.sort(sortedStudents);
        int moves = 0;
        for (int i = 0; i < sortedSeats.length; i++) {
            moves += Math.abs(sortedSeats[i] - sortedStudents[i]);
        }
        return moves;
    }
}
