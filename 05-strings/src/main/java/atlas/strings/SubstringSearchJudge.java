package atlas.strings;

public final class SubstringSearchJudge {
    public int strStr(String haystack, String needle) {
        return SubstringSearch.kmp(haystack, needle);
    }
}
