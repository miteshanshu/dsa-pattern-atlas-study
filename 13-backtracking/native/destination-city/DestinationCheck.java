import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Destination City (LeetCode 1436), standalone: a city is the destination when no path leaves it, so the
 * outgoing ends of the edges are collected and the first incoming end that is not among them is the answer.
 */
public final class DestinationCheck {
    private DestinationCheck() { }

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
        return null;
    }

    public static void main(String[] args) {
        List<List<String>> paths = new ArrayList<>();
        paths.add(Arrays.asList("London", "New York"));
        paths.add(Arrays.asList("New York", "Lima"));
        paths.add(Arrays.asList("Lima", "Sao Paulo"));
        System.out.println(destCity(paths));
    }
}
