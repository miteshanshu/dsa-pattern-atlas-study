package atlas.strings;

/** Ordinary signature; lowercase English follows the official problem promise. */
public final class AnagramJudge {
    public boolean isAnagram(String s, String t) {
        return Anagrams.lowercaseFrequency(s, t);
    }
}
