package atlas.sorting;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class FrequencyOrderingTest {
    private static int[] reference(int[] input, FrequencyOrdering.Direction direction, FrequencyOrdering.Tie tie) {
        // Independent positional selection: recount values with no production groups/comparator.
        boolean[] used = new boolean[input.length];
        int[] result = new int[input.length];
        int next = 0;
        while (next < input.length) {
            int best = -1, bestCount = 0;
            for (int i = 0; i < input.length; i++) {
                if (used[i]) continue;
                int count = 0;
                for (int value : input) if (value == input[i]) count++;
                boolean wins = best == -1;
                if (!wins && count != bestCount)
                    wins = direction == FrequencyOrdering.Direction.INCREASING ? count < bestCount : count > bestCount;
                else if (!wins && tie == FrequencyOrdering.Tie.VALUE_ASCENDING) wins = input[i] < input[best];
                else if (!wins && tie == FrequencyOrdering.Tie.VALUE_DESCENDING) wins = input[i] > input[best];
                // Equal-frequency FIRST_APPEARANCE leaves the earlier candidate selected.
                if (wins) { best = i; bestCount = count; }
            }
            for (int i = 0; i < input.length; i++) if (!used[i] && input[i] == input[best]) {
                used[i] = true;
                result[next++] = input[i];
            }
        }
        return result;
    }
    @Test void allSixContractsMatchIndependentSelectionExhaustively() {
        for (int n = 0, combinations = 1; n <= 8; n++, combinations *= 3) {
            for (int encoding = 0; encoding < combinations; encoding++) {
                int[] a = new int[n];int code = encoding;
                for (int i = 0; i < n; i++) { a[i] = code % 3 - 1; code /= 3; }
                for (var d : FrequencyOrdering.Direction.values()) for (var t : FrequencyOrdering.Tie.values()) {
                    int[] expected = reference(a, d, t);
                    assertArrayEquals(expected, FrequencyOrdering.sorted(a, d, t));
                    assertArrayEquals(expected, FrequencyOrdering.quadratic(a, d, t));
                }
            }
        }
    }
    @Test void signedExtremesOwnershipTraceLimitsAndComparatorLaws() {
        Random random = new Random(710);
        for (int trial = 0; trial < 2000; trial++) {
            int[] a = new int[random.nextInt(45)], before;
            for (int i = 0; i < a.length; i++) a[i] = switch(random.nextInt(5)) {
                case 0 -> Integer.MIN_VALUE;case 1 -> Integer.MAX_VALUE;default -> random.nextInt(11)-5;
            };
            before = a.clone();
            for (var d : FrequencyOrdering.Direction.values()) for (var t : FrequencyOrdering.Tie.values()) {
                assertArrayEquals(reference(a,d,t),FrequencyOrdering.sorted(a,d,t));
                var cmp = FrequencyOrdering.comparator(d,t);
                var groups = FrequencyOrdering.measured(a,d,t).groups();
                for (var x:groups) for(var y:groups) {
                    assertEquals(-Integer.signum(cmp.compare(y,x)),Integer.signum(cmp.compare(x,y)));
                    for (var z:groups) if(cmp.compare(x,y)<=0&&cmp.compare(y,z)<=0) assertTrue(cmp.compare(x,z)<=0);
                }
            }
            assertArrayEquals(before,a);
        }
        var d=FrequencyOrdering.Direction.INCREASING;var t=FrequencyOrdering.Tie.VALUE_DESCENDING;
        var r=FrequencyOrdering.measured(new int[]{1,2,1},d,t);int[] out=r.values();out[0]=99;
        assertArrayEquals(new int[]{2,1,1},r.values());assertThrows(UnsupportedOperationException.class,()->r.groups().clear());
        var trace=FrequencyOrdering.trace(new int[64],d,t);assertThrows(UnsupportedOperationException.class,()->trace.ranked().clear());
        assertThrows(IllegalArgumentException.class,()->FrequencyOrdering.trace(new int[65],d,t));
        assertThrows(NullPointerException.class,()->FrequencyOrdering.sorted(null,d,t));
        assertThrows(NullPointerException.class,()->FrequencyOrdering.sorted(new int[0],null,t));
        assertThrows(NullPointerException.class,()->FrequencyOrdering.quadratic(new int[0],d,null));
        int[] large = new int[100000];for(int i=0;i<large.length;i++)large[i]=i;
        var measured=FrequencyOrdering.measured(large,d,t);assertTrue(measured.comparisons()<4000000L);
        assertEquals(99999,measured.values()[0]);assertEquals(0,measured.values()[99999]);
    }
    @Test void nativeIncreasingFrequencyMatchesDirectOrder() {
        var solution = new atlas.sorting.adapters.frequencyarray.Solution();
        assertArrayEquals(new int[]{3,1,1,2,2,2},solution.frequencySort(new int[]{1,1,2,2,2,3}));
        assertArrayEquals(new int[]{1,3,3,2,2},solution.frequencySort(new int[]{2,3,1,3,2}));
        assertArrayEquals(new int[]{5,-1,4,4,-6,-6,1,1,1},solution.frequencySort(new int[]{-1,1,-6,4,5,-6,1,4,1}));
        Random random=new Random(1636);
        for(int trial=0;trial<16000;trial++){
            int[] a=new int[1+random.nextInt(100)];for(int i=0;i<a.length;i++)a[i]=random.nextInt(201)-100;
            int[] before=a.clone();assertArrayEquals(reference(a,FrequencyOrdering.Direction.INCREASING,FrequencyOrdering.Tie.VALUE_DESCENDING),solution.frequencySort(a));assertArrayEquals(before,a);
        }
    }
    private static void validText(String input,String output){
        assertEquals(input.length(),output.length());
        int[] counts=new int[128],actual=new int[128];for(char c:input.toCharArray())counts[c]++;
        boolean[] closed=new boolean[128];int previous=-1,lastFrequency=Integer.MAX_VALUE;
        for(char c:output.toCharArray()){
            actual[c]++;
            if(c!=previous){assertFalse(closed[c]);if(previous!=-1)closed[previous]=true;assertTrue(counts[c]<=lastFrequency);lastFrequency=counts[c];previous=c;}
        }
        assertArrayEquals(counts,actual);
    }
    @Test void nativeTextAcceptsAnyValidGroupedTieOrder(){
        var solution=new atlas.sorting.adapters.frequencytext.Solution();
        for(String s:new String[]{"tree","cccaaa","Aabb"})validText(s,solution.frequencySort(s));
        Random random=new Random(451);String alphabet="aAbBZz019";
        for(int trial=0;trial<14000;trial++){
            StringBuilder s=new StringBuilder();for(int i=1+random.nextInt(150);i>0;i--)s.append(alphabet.charAt(random.nextInt(alphabet.length())));
            validText(s.toString(),solution.frequencySort(s.toString()));
        }
        String maximal="a".repeat(499999)+"Z";assertEquals(maximal,solution.frequencySort(maximal));
    }
    private static int brutePop(List<Integer> stack){
        int best=-1,bestCount=-1;
        for(int i=stack.size()-1;i>=0;i--){int count=0;for(int x:stack)if(x==stack.get(i))count++;if(count>bestCount){best=i;bestCount=count;}}
        return stack.remove(best);
    }
    @Test void nativeFrequencyStackMatchesLiveHistoryRatherThanMutableHeapKeys(){
        var example=new atlas.sorting.adapters.frequencystack.FreqStack();
        for(int v:new int[]{5,7,5,7,4,5})example.push(v);
        for(int v:new int[]{5,7,5,4})assertEquals(v,example.pop());
        Random random=new Random(895);
        for(int trial=0;trial<6000;trial++){
            var actual=new atlas.sorting.adapters.frequencystack.FreqStack();List<Integer> history=new ArrayList<>();
            for(int step=0;step<70;step++){
                if(history.isEmpty()||random.nextInt(100)<58){int value=random.nextInt(11);actual.push(value);history.add(value);}
                else assertEquals(brutePop(history),actual.pop());
            }
            while(!history.isEmpty())assertEquals(brutePop(history),actual.pop());
            assertThrows(NoSuchElementException.class,actual::pop);
        }
        var maximal=new atlas.sorting.adapters.frequencystack.FreqStack();
        for(int i=0;i<10000;i++)maximal.push(i%2==0?0:1000000000);
        for(int i=9999;i>=0;i--)assertEquals(i%2==0?0:1000000000,maximal.pop());
    }
}
