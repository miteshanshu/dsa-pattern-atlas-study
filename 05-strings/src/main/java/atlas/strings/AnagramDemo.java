package atlas.strings;

public final class AnagramDemo {
    public static void main(String[] args) {
        System.out.println(Anagrams.lowercaseFrequency("anagram", "nagaram"));
        System.out.println(Anagrams.lowercaseFrequency("rat", "car"));
        String pair = new String(new char[]{0xD83D, 0xDE00});
        String reversedUnits = new String(new char[]{0xDE00, 0xD83D});
        System.out.println(Anagrams.unitMap(pair, reversedUnits));
        System.out.println(Anagrams.codePointMap(pair, reversedUnits));
    }
}
