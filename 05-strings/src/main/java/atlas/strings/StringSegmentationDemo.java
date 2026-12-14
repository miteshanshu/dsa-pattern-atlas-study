package atlas.strings;

import java.util.List;

public final class StringSegmentationDemo {
    private StringSegmentationDemo() { }
    public static void main(String[] args) {
        List<String> words = List.of("cat", "cats", "and", "sand", "dog");
        System.out.println(StringSegmentation.splitTrie("catsanddog", words));
        System.out.println(StringSegmentation.canBreakWords("catsandog", words));
        System.out.println(StringSegmentation.minExtraChars("leetscode", List.of("leet", "code", "leetcode")));
    }
}
