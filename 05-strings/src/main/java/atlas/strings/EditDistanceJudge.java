package atlas.strings;

/** LeetCode 72 uses the same lowercase ASCII and 0..500 length contract. */
public final class EditDistanceJudge {
    private EditDistanceJudge() { }
    public static int minDistance(String word1, String word2) {
        return EditDistance.distanceRolling(word1, word2);
    }
}
