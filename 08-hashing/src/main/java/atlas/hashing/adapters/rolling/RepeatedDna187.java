package atlas.hashing.adapters.rolling;

public final class RepeatedDna187 {
    public java.util.List<String> findRepeatedDnaSequences(String s) {
        java.util.Objects.requireNonNull(s, "s");
        byte[] seen = new byte[1 << 20];
        java.util.ArrayList<String> result = new java.util.ArrayList<>();
        int key = 0, mask = (1 << 20) - 1;
        for (int i = 0; i < s.length(); i++) {
            int digit = switch (s.charAt(i)) {
                case 'A' -> 0;
                case 'C' -> 1;
                case 'G' -> 2;
                case 'T' -> 3;
                default -> throw new IllegalArgumentException("DNA alphabet");
            };
            key = ((key << 2) | digit) & mask;
            if (i >= 9) {
                if (seen[key] == 1) result.add(s.substring(i - 9, i + 1));
                if (seen[key] < 2) seen[key]++;
            }
        }
        return result;
    }
}
