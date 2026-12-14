package atlas.strings;

public final class RansomNoteJudge {
    public boolean canConstruct(String ransomNote, String magazine) {
        return CharacterFrequencies.canConstructLowercase(ransomNote, magazine);
    }
}
