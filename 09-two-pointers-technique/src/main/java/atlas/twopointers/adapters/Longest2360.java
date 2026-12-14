package atlas.twopointers.adapters;

public final class Longest2360 {
  public int longestCycle(int[] edges) {
    int[] stamp = new int[edges.length];
    int time = 0;
    int answer = -1;
    for (int root = 0; root < edges.length; root++) {
      if (stamp[root] != 0) continue;
      int firstTime = time + 1;
      int node = root;
      while (node >= 0 && stamp[node] == 0) {
        stamp[node] = ++time;
        node = edges[node];
      }
      if (node >= 0 && stamp[node] >= firstTime) {
        answer = Math.max(answer, time - stamp[node] + 1);
      }
    }
    return answer;
  }
}
