package atlas.sorting.adapters.multiconditionlogs;

import java.util.Arrays;
import java.util.Comparator;

public class Solution {
    private record Log(String original, String identifier, String content,
                       boolean digit, int sourceIndex) { }

    public String[] reorderLogFiles(String[] logs) {
        Log[] decorated = new Log[logs.length];
        for (int i = 0; i < logs.length; i++) {
            int split = logs[i].indexOf(' ');
            String content = logs[i].substring(split + 1);
            decorated[i] = new Log(logs[i], logs[i].substring(0, split), content,
                    content.charAt(0) >= '0' && content.charAt(0) <= '9', i);
        }
        Comparator<Log> order = (a, b) -> {
            if (a.digit() != b.digit()) return a.digit() ? 1 : -1;
            if (a.digit()) return Integer.compare(a.sourceIndex(), b.sourceIndex());
            int content = a.content().compareTo(b.content());
            if (content != 0) return content;
            int identifier = a.identifier().compareTo(b.identifier());
            return identifier != 0 ? identifier : Integer.compare(a.sourceIndex(), b.sourceIndex());
        };
        Arrays.sort(decorated, order);
        String[] result = new String[logs.length];
        for (int i = 0; i < logs.length; i++) result[i] = decorated[i].original();
        return result;
    }
}
