package atlas.atdecode;

/** The reference the decode row is checked against, written as a recursive descent. */
public final class DecodeOracle {
    private DecodeOracle() {
    }

    public static String decode(String s) {
        int[] pos = {0};
        return parse(s, pos);
    }

    private static String parse(String s, int[] pos) {
        StringBuilder out = new StringBuilder();
        int repeat = 0;
        while (pos[0] < s.length()) {
            char c = s.charAt(pos[0]);
            if (c >= '0' && c <= '9') {
                repeat = repeat * 10 + (c - '0');
                pos[0]++;
            } else if (c == '[') {
                pos[0]++;
                String inner = parse(s, pos);
                for (int t = 0; t < repeat; t++) {
                    out.append(inner);
                }
                repeat = 0;
            } else if (c == ']') {
                pos[0]++;
                return out.toString();
            } else {
                out.append(c);
                pos[0]++;
            }
        }
        return out.toString();
    }

    public static int longestPath(String input) {
        String[] lines = input.split("\n", -1);
        java.util.List<Integer> depth = new java.util.ArrayList<>();
        int best = 0;
        for (String line : lines) {
            int tabs = 0;
            while (tabs < line.length() && line.charAt(tabs) == '\t') {
                tabs++;
            }
            String name = line.substring(tabs);
            int total = name.length() + (tabs == 0 ? 0 : 1);
            if (tabs < depth.size()) {
                depth = new java.util.ArrayList<>(depth.subList(0, tabs));
            }
            int running = (tabs == 0 ? 0 : depth.get(depth.size() - 1)) + total;
            depth.add(running);
            if (name.indexOf('.') >= 0) {
                best = Math.max(best, running);
            }
        }
        return best;
    }

    public static boolean validCode(String code) {
        if (code.isEmpty() || code.charAt(0) != '<') {
            return false;
        }
        java.util.List<String> open = new java.util.ArrayList<>();
        java.util.List<Boolean> filled = new java.util.ArrayList<>();
        int i = 0;
        int n = code.length();
        while (i < n) {
            if (i > 0 && open.isEmpty()) {
                return false;
            }
            if (code.startsWith("<![CDATA[", i)) {
                int j = code.indexOf("]]>", i + 9);
                if (j < 0) {
                    return false;
                }
                if (!filled.isEmpty()) {
                    filled.set(filled.size() - 1, true);
                }
                i = j + 3;
            } else if (code.startsWith("</", i)) {
                int j = code.indexOf('>', i + 2);
                if (j < 0) {
                    return false;
                }
                String name = code.substring(i + 2, j);
                if (open.isEmpty() || !open.get(open.size() - 1).equals(name)) {
                    return false;
                }
                if (!filled.get(filled.size() - 1)) {
                    return false;
                }
                open.remove(open.size() - 1);
                filled.remove(filled.size() - 1);
                i = j + 1;
            } else if (code.charAt(i) == '<') {
                int j = code.indexOf('>', i + 1);
                if (j < 0) {
                    return false;
                }
                String name = code.substring(i + 1, j);
                if (name.isEmpty() || name.length() > 9) {
                    return false;
                }
                for (int k = 0; k < name.length(); k++) {
                    char c = name.charAt(k);
                    if (c < 'A' || c > 'Z') {
                        return false;
                    }
                }
                if (!filled.isEmpty()) {
                    filled.set(filled.size() - 1, true);
                }
                open.add(name);
                filled.add(false);
                i = j + 1;
            } else {
                if (!filled.isEmpty()) {
                    filled.set(filled.size() - 1, true);
                }
                i++;
            }
        }
        return open.isEmpty();
    }
}
