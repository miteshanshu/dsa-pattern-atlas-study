package atlas.hashing;

import atlas.hashing.CommonElements;
import atlas.hashing.adapters.common.*;
import java.util.*;
final class CommonElementsTest {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 static Set<Integer> set(int[] a){Set<Integer>s=new TreeSet<>();for(int v:a)s.add(v);return s;}
 static Set<Integer> oracle(int[]a,int[]b){Set<Integer>s=new TreeSet<>();for(int x:a)for(int y:b)if(x==y)s.add(x);return s;}
 static int[] order(int[]a,int[]b){List<Integer>v=new ArrayList<>();for(int x:a){boolean hit=false;for(int y:b)if(x==y)hit=true;if(hit&&!v.contains(x))v.add(x);}return v.stream().mapToInt(Integer::intValue).toArray();}
 static void verify(int[]a,int[]b){int[] ac=a.clone(),bc=b.clone();Set<Integer>o=oracle(a,b);int[]hash=CommonElements.byHashRemoval(a,b),nested=CommonElements.byNestedScan(a,b),sorted=CommonElements.bySortedCopies(a,b);for(int[]r:List.of(hash,nested,sorted,new Intersection349().intersection(a,b))){check(r.length==set(r).size());check(set(r).equals(o));}check(Arrays.equals(nested,order(a,b)));check(Arrays.equals(hash,a.length<=b.length?order(b,a):order(a,b)));for(int i=1;i<sorted.length;i++)check(sorted[i-1]<sorted[i]);check(Arrays.equals(a,ac)&&Arrays.equals(b,bc));if(hash.length>0)hash[0]^=123;check(Arrays.equals(a,ac)&&Arrays.equals(b,bc));}
 static long nameOracle(String[]ideas){Set<String>s=new TreeSet<>(Arrays.asList(ideas));long n=0;for(String a:ideas)for(String b:ideas)if(!a.equals(b)&&!s.contains(b.charAt(0)+a.substring(1))&&!s.contains(a.charAt(0)+b.substring(1)))n++;return n;}
 static void permutations(int[]a,int at,List<int[]>out){if(at==a.length){out.add(a.clone());return;}for(int i=at;i<a.length;i++){int v=a[i];a[i]=a[at];a[at]=v;permutations(a,at+1,out);v=a[i];a[i]=a[at];a[at]=v;}}
 static int cases;
 @org.junit.jupiter.api.Test
 void independentOracleCases(){
  List<int[]> arrays=new ArrayList<>();for(int n=0;n<=4;n++){int total=(int)Math.pow(3,n);for(int m=0;m<total;m++){int[]a=new int[n];int v=m;for(int i=0;i<n;i++){a[i]=v%3-1;v/=3;}arrays.add(a);}}
  for(int[]a:arrays)for(int[]b:arrays){verify(a,b);cases++;}
  Random random=new Random(815349);for(int t=0;t<10000;t++){int[]a=new int[random.nextInt(80)],b=new int[random.nextInt(80)];for(int i=0;i<a.length;i++)a[i]=random.nextInt(21)-10;for(int i=0;i<b.length;i++)b[i]=random.nextInt(21)-10;verify(a,b);cases++;}verify(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE,0,Integer.MIN_VALUE},new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE});
  int prefixes=0;PrefixCommon2657 p=new PrefixCommon2657();for(int n=1;n<=5;n++){int[]a=new int[n];for(int i=0;i<n;i++)a[i]=i+1;List<int[]>ps=new ArrayList<>();permutations(a,0,ps);for(int[]x:ps)for(int[]y:ps){int[]got=p.findThePrefixCommonArray(x,y);for(int i=0;i<n;i++)check(got[i]==oracle(Arrays.copyOf(x,i+1),Arrays.copyOf(y,i+1)).size());prefixes++;}}
  List<String>universe=new ArrayList<>();for(char c='a';c<='d';c++)for(String s:List.of("","a","bb"))universe.add(c+s);NamingCompany2306 name=new NamingCompany2306();int names=0;for(int mask=0;mask<(1<<universe.size());mask++){List<String>s=new ArrayList<>();for(int i=0;i<universe.size();i++)if((mask&(1<<i))!=0)s.add(universe.get(i));String[]a=s.toArray(String[]::new);check(name.distinctNames(a)==nameOracle(a));names++;}check(name.distinctNames(new String[]{"coffee","donuts","time","toffee"})==6);
  String[]wide=new String[50000];long[]counts=new long[26];for(int i=0;i<50000;i++){int k=i;StringBuilder suffix=new StringBuilder();for(int j=0;j<4;j++){suffix.append((char)('a'+k%26));k/=26;}int c=i%26;counts[c]++;wide[i]=(char)('a'+c)+suffix.toString();}long expected=50000L*50000;for(long count:counts)expected-=count*count;check(expected>Integer.MAX_VALUE);check(name.distinctNames(wide)==expected);

  int nulls=0;for(Runnable r:List.<Runnable>of(()->CommonElements.byHashRemoval(null,new int[0]),()->CommonElements.byHashRemoval(new int[0],null),()->CommonElements.byNestedScan(null,new int[0]),()->CommonElements.byNestedScan(new int[0],null),()->CommonElements.bySortedCopies(null,new int[0]),()->CommonElements.bySortedCopies(new int[0],null)))try{r.run();throw new AssertionError();}catch(NullPointerException ok){nulls++;}
  System.out.println(cases+" array pairs;"+prefixes+" permutation pairs;"+names+" name subsets;long-count stress;"+nulls+" null contracts passed");
 }
}
