package atlas.atpostfix;

/** 640: solve a linear equation by collecting the coefficient of x and the constant on each side. */
public final class Q640 {
    private Q640() {
    }

    public static String solveEquation(String equation) {
        int eq = equation.indexOf('=');
        int[] left = collect(equation.substring(0, eq));
        int[] right = collect(equation.substring(eq + 1));
        int a = left[0] - right[0];
        int b = right[1] - left[1];
        if (a == 0) {
            return b == 0 ? "Infinite solutions" : "No solution";
        }
        return "x=" + (b / a);
    }

    private static int[] collect(String side) {
        int coef = 0;
        int constant = 0;
        int sign = 1;
        int i = 0;
        while (i < side.length()) {
            char c = side.charAt(i);
            if (c == '+' || c == '-') {
                sign = c == '+' ? 1 : -1;
                i++;
            } else {
                int num = 0;
                boolean has = false;
                while (i < side.length() && Character.isDigit(side.charAt(i))) {
                    num = num * 10 + (side.charAt(i) - '0');
                    i++;
                    has = true;
                }
                if (i < side.length() && side.charAt(i) == 'x') {
                    coef += sign * (has ? num : 1);
                    i++;
                } else {
                    constant += sign * num;
                }
                sign = 1;
            }
        }
        return new int[] {coef, constant};
    }
}
