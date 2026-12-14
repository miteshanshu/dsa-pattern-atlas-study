package atlas.searching;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class LinearSearchJudgeTest {
    @Test void officialExamples() {
        LinearSearchJudge s=new LinearSearchJudge();int[] a={1,2,5,2,3};
        assertEquals(List.of(1,2),s.targetIndices(a,2));
        assertEquals(List.of(3),s.targetIndices(a,3));
        assertEquals(List.of(4),s.targetIndices(a,5));
        assertEquals(List.of(),s.targetIndices(a,4));
        assertEquals(List.of(0,1),s.findWordsContaining(new String[]{"leet","code"},'e'));
        assertEquals(List.of(0,2),s.findWordsContaining(new String[]{"abc","bcd","aaaa","cbc"},'a'));
        assertEquals(List.of(),s.findWordsContaining(new String[]{"abc","bcd","aaaa","cbc"},'z'));
    }
    @Test void officialMaximumsAndValidation() {
        LinearSearchJudge s=new LinearSearchJudge();int[] a=new int[100];Arrays.fill(a,100);
        assertEquals(100,s.targetIndices(a,100).size());
        String[] words=new String[50];Arrays.fill(words,"a".repeat(49)+"z");
        assertEquals(50,s.findWordsContaining(words,'z').size());
        assertThrows(NullPointerException.class,()->s.targetIndices(null,1));
        for(int[] bad:List.of(new int[0],new int[101],new int[]{0},new int[]{101}))assertThrows(IllegalArgumentException.class,()->s.targetIndices(bad,1));
        assertThrows(IllegalArgumentException.class,()->s.targetIndices(new int[]{1},0));
        assertThrows(IllegalArgumentException.class,()->s.targetIndices(new int[]{1},101));
        assertThrows(NullPointerException.class,()->s.findWordsContaining(null,'a'));
        assertThrows(NullPointerException.class,()->s.findWordsContaining(new String[]{"a",null},'a'));
        for(String[] bad:List.of(new String[0],new String[51],new String[]{""},new String[]{"a".repeat(51)},new String[]{"A"}))assertThrows(IllegalArgumentException.class,()->s.findWordsContaining(bad,'a'));
        assertThrows(IllegalArgumentException.class,()->s.findWordsContaining(new String[]{"a"},'A'));
    }
}
