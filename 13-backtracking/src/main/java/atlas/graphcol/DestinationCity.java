package atlas.graphcol;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Destination City (LeetCode 1436): every path is one edge of a chain, so a city is the destination when
 * no path starts there. The constraint is read on the outgoing side of the edges alone.
 */
public final class DestinationCity {
    private DestinationCity() { }

    public static String destCity(List<List<String>> paths) {
        Set<String> leaving = new HashSet<>();
        for (List<String> path : paths) {
            leaving.add(path.get(0));
        }
        for (List<String> path : paths) {
            if (!leaving.contains(path.get(1))) {
                return path.get(1);
            }
        }
        throw new IllegalArgumentException("the paths must form one chain");
    }
}
