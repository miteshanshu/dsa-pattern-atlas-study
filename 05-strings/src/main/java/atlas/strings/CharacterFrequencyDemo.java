package atlas.strings;

public final class CharacterFrequencyDemo {
    private CharacterFrequencyDemo() { }
    public static void main(String[] args) {
        System.out.println(CharacterFrequencies.lowercase("banana")[0]);
        System.out.println(CharacterFrequencies.units("baba!"));
        System.out.println(CharacterFrequencies.codePoints("a\uD83D\uDE00a"));
        System.out.println(CharacterFrequencies.canConstructLowercase("aa", "aab"));
    }
}
