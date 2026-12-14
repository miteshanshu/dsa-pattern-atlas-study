class Solution {
    public boolean squareIsWhite(String coordinates) {
        int file = coordinates.charAt(0) - 'a';
        int rank = coordinates.charAt(1) - '1';
        return (file + rank) % 2 == 1;
    }
}
