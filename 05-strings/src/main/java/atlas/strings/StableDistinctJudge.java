package atlas.strings;

/** GeeksforGeeks String Duplicates Removal: mixed case is significant. */
public final class StableDistinctJudge {
    public String removeDuplicates(String s) {
        return StableDistinct.unitsWithSet(s);
    }
}
