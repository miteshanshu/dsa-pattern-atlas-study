package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** 127 Word Ladder: the shortest chain of one-letter steps from one word to another. */
public final class Q127 {
    private Q127() {
    }

    /**
     * The number of words in the shortest chain from beginWord to endWord, or zero when there is
     * none. The graph is never built: a word's neighbours are every word of the list that is one
     * letter away.
     */
    public static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (beginWord == null || endWord == null || wordList == null) {
            throw new IllegalArgumentException("two words and a list are required");
        }
        if (beginWord.length() != endWord.length()) {
            throw new IllegalArgumentException("both words are the same length");
        }
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(endWord)) {
            return 0;
        }
        Set<String> seen = new HashSet<>();
        seen.add(beginWord);
        Deque<String> queue = new ArrayDeque<>();
        queue.addLast(beginWord);
        int length = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int taken = 0; taken < size; taken++) {
                String word = queue.pollFirst();
                for (String next : neighbours(word, words)) {
                    if (next.equals(endWord)) {
                        return length + 1;
                    }
                    if (seen.add(next)) {
                        queue.addLast(next);
                    }
                }
            }
            length++;
        }
        return 0;
    }

    private static List<String> neighbours(String word, Set<String> words) {
        List<String> answer = new ArrayList<>();
        char[] letters = word.toCharArray();
        for (int place = 0; place < letters.length; place++) {
            char was = letters[place];
            for (char candidate = 'a'; candidate <= 'z'; candidate++) {
                if (candidate == was) {
                    continue;
                }
                letters[place] = candidate;
                String other = new String(letters);
                if (words.contains(other)) {
                    answer.add(other);
                }
            }
            letters[place] = was;
        }
        return answer;
    }
}
