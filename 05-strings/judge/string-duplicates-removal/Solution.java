class Solution {
    String removeDuplicates(String s) {
        java.util.Set<Character> seen = new java.util.HashSet<>();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char unit = s.charAt(i);
            if (seen.add(unit)) result.append(unit);
        }
        return result.toString();
    }
}
