public final class Templates {
public static long countZeroSum(int[] values) {
    java.util.Objects.requireNonNull(values, "values");
    java.util.Map<Long, Long> frequency = new java.util.HashMap<>();
    frequency.put(0L, 1L);
    long state = 0, answer = 0;
    for (int value : values) {
        state += value;
        long earlier = frequency.getOrDefault(state, 0L);
        answer += earlier;
        frequency.put(state, earlier + 1);
    }
    return answer;
}
public static long countEqualBoundaryPairs(long[] states) {
    java.util.Objects.requireNonNull(states, "states");
    java.util.Map<Long, Long> seen = new java.util.HashMap<>();
    long answer = 0;
    for (long state : states) {
        long earlier = seen.getOrDefault(state, 0L);
        answer += earlier;
        seen.put(state, earlier + 1);
    }
    return answer;
}
public static void main(String[] z) {
 java.util.Random random=new java.util.Random(819);
 for(int trial=0;trial<10000;trial++) {
  int[] a=new int[random.nextInt(25)];long[] prefix=new long[a.length+1];
  for(int i=0;i<a.length;i++){a[i]=random.nextInt(9)-4;prefix[i+1]=prefix[i]+a[i];}
  long expected=0;for(int l=0;l<a.length;l++)for(int r=l;r<a.length;r++){
   long sum=0;for(int i=l;i<=r;i++)sum+=a[i];if(sum==0)expected++;
  }
  if(countZeroSum(a)!=expected||countEqualBoundaryPairs(prefix)!=expected)throw new AssertionError();
 }
 System.out.println("both exact pattern templates passed10000oracle queries");
}
}