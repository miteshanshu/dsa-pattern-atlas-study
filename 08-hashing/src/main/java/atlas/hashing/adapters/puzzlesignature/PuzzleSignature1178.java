package atlas.hashing.adapters.puzzlesignature;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PuzzleSignature1178 {
    public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (String word : words) {
            int mask = 0;
            for (int i = 0; i < word.length(); i++) mask |= 1 << (word.charAt(i) - 'a');
            if (Integer.bitCount(mask) <= 7) frequency.merge(mask, 1, Integer::sum);
        }
        List<Integer> answer = new ArrayList<>();
        for (String puzzle : puzzles) {
            int required = 1 << (puzzle.charAt(0) - 'a');
            int optional = 0;
            for (int i = 1; i < puzzle.length(); i++) optional |= 1 << (puzzle.charAt(i) - 'a');
            int count = 0;
            int subset = optional;
            while (true) {
                count += frequency.getOrDefault(subset | required, 0);
                if (subset == 0) break;
                subset = (subset - 1) & optional;
            }
            answer.add(count);
        }
        return answer;
    }
}
