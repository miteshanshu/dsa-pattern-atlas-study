package atlas.atrotate;

/** 1957. Delete Characters to Make Fancy String: a survivor stack that refuses a third equal. */
public final class Q1957 {
    public String makeFancy(String s) {
        StringBuilder kept = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int size = kept.length();
            if (size >= 2 && kept.charAt(size - 1) == c && kept.charAt(size - 2) == c) {
                continue;
            }
            kept.append(c);
        }
        return kept.toString();
    }
}
