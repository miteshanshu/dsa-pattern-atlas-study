package atlas.strings;

public final class CommonPrefixDemo {
    private CommonPrefixDemo() { }
    public static void main(String[] args) {
        String[] words = {"flower", "flow", "flight"};
        System.out.println(CommonPrefixes.vertical(words));
        System.out.println(CommonPrefixes.horizontal(words));
        System.out.println(CommonPrefixes.sortedExtremes(words));
        System.out.println(CommonPrefixes.trie(words));
        System.out.println(CommonPrefixes.trie(new String[]{"flow", "flower"}));
    }
}
