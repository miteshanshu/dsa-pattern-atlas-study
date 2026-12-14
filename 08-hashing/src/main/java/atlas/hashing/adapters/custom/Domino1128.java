package atlas.hashing.adapters.custom;

public final class Domino1128 {
    public int numEquivDominoPairs(int[][] dominoes) {
        java.util.Map<Key,Integer> seen = new java.util.HashMap<>();
        int answer = 0;
        for (int[] d : dominoes) {
            Key key = new Key(Math.min(d[0],d[1]),Math.max(d[0],d[1]));
            int before = seen.getOrDefault(key,0);
            answer += before;
            seen.put(key,before+1);
        }
        return answer;
    }
    private record Key(int low, int high) { }
}
