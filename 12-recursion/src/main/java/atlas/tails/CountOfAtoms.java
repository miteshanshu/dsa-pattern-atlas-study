package atlas.tails;

import java.util.Map;
import java.util.TreeMap;

/** Standalone solution: a call scans the formula from a position and adds what it reads to the map it was given. A group in parentheses gets a new map, which is multiplied and then added. Each call ends by calling for the position after the token it read. */
public final class CountOfAtoms {
    public String countOfAtoms(String formula) {
        Map<String, Integer> total = new TreeMap<>();
        scan(formula, 0, total);
        StringBuilder out = new StringBuilder();
        for (Map.Entry<String, Integer> e : total.entrySet()) {
            out.append(e.getKey());
            if (e.getValue() > 1) out.append(e.getValue());
        }
        return out.toString();
    }

    /** Reads tokens from i until a closing parenthesis or the end, and returns the position where it stopped. */
    private int scan(String f, int i, Map<String, Integer> acc) {
        if (i == f.length() || f.charAt(i) == ')') return i;
        if (f.charAt(i) == '(') {
            Map<String, Integer> inner = new TreeMap<>();
            int close = scan(f, i + 1, inner);
            int j = close + 1;
            int times = 0;
            while (j < f.length() && Character.isDigit(f.charAt(j))) times = times * 10 + (f.charAt(j++) - '0');
            if (times == 0) times = 1;
            for (Map.Entry<String, Integer> e : inner.entrySet()) acc.merge(e.getKey(), e.getValue() * times, Integer::sum);
            return scan(f, j, acc);
        }
        int j = i + 1;
        while (j < f.length() && Character.isLowerCase(f.charAt(j))) j++;
        String name = f.substring(i, j);
        int count = 0;
        while (j < f.length() && Character.isDigit(f.charAt(j))) count = count * 10 + (f.charAt(j++) - '0');
        if (count == 0) count = 1;
        acc.merge(name, count, Integer::sum);
        return scan(f, j, acc);
    }
}
