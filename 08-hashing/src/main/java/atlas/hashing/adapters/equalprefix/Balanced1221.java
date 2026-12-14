package atlas.hashing.adapters.equalprefix;

import java.util.Objects;

public final class Balanced1221 {
    public int balancedStringSplit(String s) {
        Objects.requireNonNull(s, "s");
        int balance = 0, pieces = 0;
        for (int i = 0; i < s.length(); i++) {
            char symbol = s.charAt(i);
            if (symbol == 'L') balance--;
            else if (symbol == 'R') balance++;
            else throw new IllegalArgumentException("only L and R are allowed");
            if (balance == 0) pieces++;
        }
        if (balance != 0) throw new IllegalArgumentException("whole string must be balanced");
        return pieces;
    }
}
