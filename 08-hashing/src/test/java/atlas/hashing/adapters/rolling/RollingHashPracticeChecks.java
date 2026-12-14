package atlas.hashing.adapters.rolling;
import java.util.*;
public final class RollingHashPracticeChecks {
    static long checks;
    public static void run() {
        Random r=new Random(8171044);
        FirstOccurrence28 first=new FirstOccurrence28();RepeatedDna187 dna=new RepeatedDna187();LongestDuplicate1044 longest=new LongestDuplicate1044();
        for(int round=0;round<18000;round++) {
            int n=r.nextInt(27);StringBuilder b=new StringBuilder();
            for(int i=0;i<n;i++)b.append((char)('a'+r.nextInt(4)));
            String s=b.toString();int expected=oracle(s);String answer=longest.longestDupSubstring(s);
            valid(s,answer,expected);
            valid(s,longest.longest(s,1,2),expected);valid(s,longest.longest(s,2,3),expected);
            String pattern=round%2==0?s.substring(r.nextInt(n+1)):("aab"+(char)('a'+r.nextInt(4)));
            equal(first.strStr(s,pattern),s.indexOf(pattern));
            checks++;
        }
        for(int round=0;round<2500;round++) {
            int n=r.nextInt(101);StringBuilder b=new StringBuilder();
            for(int i=0;i<n;i++)b.append("ACGT".charAt(r.nextInt(4)));
            String s=round%5==0?"A".repeat(n):b.toString();Map<String,Integer> count=new HashMap<>();
            for(int i=0;i+10<=s.length();i++)count.merge(s.substring(i,i+10),1,Integer::sum);
            Set<String> expected=new HashSet<>();count.forEach((k,v)->{if(v>1)expected.add(k);});
            List<String> got=dna.findRepeatedDnaSequences(s);if(got.size()!=new HashSet<>(got).size()||!new HashSet<>(got).equals(expected))throw new AssertionError("DNA");checks++;
        }
        String big="a".repeat(30000);valid(big,longest.longestDupSubstring(big),29999);
        if(!dna.findRepeatedDnaSequences("A".repeat(100000)).equals(List.of("A".repeat(10))))throw new AssertionError("bigDNA");
        equal(first.strStr("a".repeat(10000),"a".repeat(9999)+"b"),-1);
        valid("banana",longest.longestDupSubstring("banana"),3);valid("abcd",longest.longestDupSubstring("abcd"),0);
        try{dna.findRepeatedDnaSequences("ACX");throw new AssertionError("alphabet");}catch(IllegalArgumentException expected){}
        System.out.println("practice independent brute-force/collision/reuse/domain checks="+checks);
    }
    static int oracle(String s){int best=0;for(int a=0;a<s.length();a++)for(int b=a+1;b<s.length();b++){int k=0;while(b+k<s.length()&&s.charAt(a+k)==s.charAt(b+k))k++;best=Math.max(best,k);}return best;}
    static void valid(String s,String answer,int n){if(answer.length()!=n)throw new AssertionError("length");if(n>0){int a=s.indexOf(answer);if(a<0||s.indexOf(answer,a+1)<0)throw new AssertionError("duplicate");}checks++;}
    static void equal(int a,int b){if(a!=b)throw new AssertionError("first");checks++;}
}
