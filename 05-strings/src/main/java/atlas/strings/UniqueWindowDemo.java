package atlas.strings;

public final class UniqueWindowDemo {
    private UniqueWindowDemo() { }
    public static void main(String[] args) {
        for (String value : new String[]{"abcabcbb", "bbbbb", "pwwkew", "abba"}) {
            UniqueWindows.Range range = UniqueWindows.byLastSeen(value);
            System.out.println(value.substring(range.start(), range.end()) + " " + range.length());
        }
    }
}
