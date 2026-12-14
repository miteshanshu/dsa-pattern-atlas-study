package atlas.hashing;

import atlas.hashing.adapters.puzzlesignature.PuzzleSignature1178;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class CanonicalPracticeTest {
    private static List<Integer> direct(String[] words, String[] puzzles) {
        List<Integer> result = new ArrayList<>();
        for (String puzzle : puzzles) {
            int count = 0;
            for (String word : words) {
                boolean valid = word.indexOf(puzzle.charAt(0)) >= 0;
                for (int i = 0; valid && i < word.length(); i++) {
                    if (puzzle.indexOf(word.charAt(i)) < 0) valid = false;
                }
                if (valid) count++;
            }
            result.add(count);
        }
        return result;
    }
    @Test void bothOfficialPuzzleExamples() {
        var solver = new PuzzleSignature1178();
        assertEquals(List.of(1,1,3,2,4,0),solver.findNumOfValidWords(
                new String[]{"aaaa","asas","able","ability","actt","actor","access"},
                new String[]{"aboveyz","abrodyz","abslute","absoryz","actresz","gaswxyz"}));
        assertEquals(List.of(0,1,3,2,0),solver.findNumOfValidWords(
                new String[]{"apple","pleas","please"},
                new String[]{"aelwxyz","aelpxyz","aelpsxy","saelpxy","xaelpsy"}));
    }
    @Test void presenceEquivalenceDiffersFromAnagramEquivalence() {
        String[] words={"aaaa","aaaa","aaab","abbb","bbbb","abcdefgh","cccc"};
        String[] before=words.clone(),puzzles={"abcdefg","bcdefgh","azbcdef"};
        assertEquals(direct(words,puzzles),new PuzzleSignature1178().findNumOfValidWords(words,puzzles));
        assertArrayEquals(before,words);
        assertNotEquals(CanonicalBuckets.Signature.of("aaab"),CanonicalBuckets.Signature.of("abbb"));
        assertEquals(List.of(4,1,4),new PuzzleSignature1178().findNumOfValidWords(words,puzzles));
    }
    @Test void seededDirectCharacterOracleAndRepeatedCalls() {
        Random random=new Random(8111178L);var solver=new PuzzleSignature1178();
        for(int trial=0;trial<1000;trial++) {
            String[] words=new String[1+random.nextInt(30)],puzzles=new String[1+random.nextInt(10)];
            for(int i=0;i<words.length;i++) {
                char[] text=new char[4+random.nextInt(47)];
                for(int j=0;j<text.length;j++)text[j]=(char)('a'+random.nextInt(10));
                words[i]=new String(text);
            }
            for(int i=0;i<puzzles.length;i++) {
                char[] alphabet="abcdefghij".toCharArray();
                for(int j=alphabet.length-1;j>0;j--) {
                    int k=random.nextInt(j+1);char c=alphabet[j];alphabet[j]=alphabet[k];alphabet[k]=c;
                }
                puzzles[i]=new String(alphabet,0,7);
            }
            String[] a=words.clone(),b=puzzles.clone();
            var expected=direct(words,puzzles);assertEquals(expected,solver.findNumOfValidWords(words,puzzles));
            assertEquals(expected,solver.findNumOfValidWords(words,puzzles));
            assertArrayEquals(a,words);assertArrayEquals(b,puzzles);
        }
    }
    @Test void largestWordFrequencyAndEachRequiredLetter() {
        String[] words=new String[100000];java.util.Arrays.fill(words,"aaaa");
        assertEquals(List.of(100000,0,100000),new PuzzleSignature1178().findNumOfValidWords(
                words,new String[]{"abcdefg","bcdefga","axyzuvw"}));
        String[] all={"aaaa","bbbb","cccc","dddd","eeee","ffff","gggg"};
        for(String puzzle:new String[]{"abcdefg","bcdefga","cdefgab","defgabc","efgabcd","fgabcde","gabcdef"})
            assertEquals(List.of(1),new PuzzleSignature1178().findNumOfValidWords(all,new String[]{puzzle}));
    }
}
