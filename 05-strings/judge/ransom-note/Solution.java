class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] available = new int[26];
        for (int i = 0; i < magazine.length(); i++) available[magazine.charAt(i) - 'a']++;
        for (int i = 0; i < ransomNote.length(); i++) {
            int index = ransomNote.charAt(i) - 'a';
            if (available[index] == 0) return false;
            available[index]--;
        }
        return true;
    }
}
