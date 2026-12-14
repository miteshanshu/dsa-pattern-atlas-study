package atlas.strings;

import java.util.List;

public final class AnagramGroupJudge {
    public List<List<String>> groupAnagrams(String[] strs) {
        return AnagramGroups.lowercaseFrequency(strs);
    }
}
