package atlas.strings;

public final class AnagramGroupDemo {
    private AnagramGroupDemo() { }
    public static void main(String[] args) {
        System.out.println(AnagramGroups.lowercaseFrequency(
                new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
        System.out.println(AnagramGroups.sortedUnits(new String[]{"", "", "a"}));
    }
}
