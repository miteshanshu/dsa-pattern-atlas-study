import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public String destCity(List<List<String>> paths) {
        Set<String> leaving = new HashSet<>();
        for (List<String> path : paths) {
            leaving.add(path.get(0));
        }
        for (List<String> path : paths) {
            if (!leaving.contains(path.get(1))) {
                return path.get(1);
            }
        }
        return "";
    }
}
