package atlas.strings;

public final class CommonPrefixJudge {
    public String longestCommonPrefix(String[] strs) {
        return CommonPrefixes.vertical(strs);
    }
}
