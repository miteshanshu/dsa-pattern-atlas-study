/** Determine Color of a Chessboard Square (LeetCode 1812), standalone: file plus rank is odd when white. */
public final class ColorSquare {
    public static boolean squareIsWhite(String coordinates) {
        int file = coordinates.charAt(0) - 'a';
        int rank = coordinates.charAt(1) - '1';
        return (file + rank) % 2 == 1;
    }

    public static void main(String[] args) {
        System.out.println("a1 -> " + squareIsWhite("a1"));
        System.out.println("h3 -> " + squareIsWhite("h3"));
        System.out.println("c7 -> " + squareIsWhite("c7"));
    }
}
