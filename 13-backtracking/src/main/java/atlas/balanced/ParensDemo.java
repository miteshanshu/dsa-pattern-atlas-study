package atlas.balanced;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Prints the lesson walk and the official examples of the three problems. */
public final class ParensDemo {
    private ParensDemo() { }

    public static void main(String[] args) {
        for (int pairs : new int[] {3, 4}) {
            GenerateParens.Result r = GenerateParens.walk(pairs);
            System.out.println(pairs + " pairs strings=" + r.count() + " calls=" + r.calls() + " placed=" + r.placed()
                    + " refused=" + r.refused() + " depth=" + r.depth());
        }
        System.out.println("  " + GenerateParens.strings(3));
        boolean same = true;
        for (int pairs = 0; pairs <= 6; pairs++) {
            List<String> walk = new ArrayList<>(GenerateParens.strings(pairs));
            List<String> oracle = new ArrayList<>(ParensOracle.strings(pairs));
            Collections.sort(walk);
            Collections.sort(oracle);
            same = same && walk.equals(oracle);
        }
        System.out.println("oracle same=" + same);
        System.out.println("1614 -> " + NestingDepth.maxDepth("(1+(2*3)+((8)/4))+1"));
        System.out.println("921 -> " + MinAddValid.minAddToMakeValid("())"));
        System.out.println("1106 -> " + BooleanExpr.parse("&(|(f))"));
        System.out.println("1106 or -> " + BooleanExpr.parse("|(f,f,f,t)"));
        System.out.println("1106 not -> " + BooleanExpr.parse("!(&(f,t))"));
    }
}
