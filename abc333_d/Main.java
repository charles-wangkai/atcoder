import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int[] u = new int[N - 1];
      int[] v = new int[N - 1];
      for (int i = 0; i < N - 1; ++i) {
        u[i] = sc.nextInt();
        v[i] = sc.nextInt();
      }

      System.out.println(solve(u, v));
    }
  }

  static int solve(int[] u, int[] v) {
    int N = u.length + 1;

    @SuppressWarnings("unchecked")
    List<Integer>[] adjLists = new List[N];
    for (int i = 0; i < adjLists.length; ++i) {
      adjLists[i] = new ArrayList<>();
    }
    for (int i = 0; i < u.length; ++i) {
      adjLists[u[i] - 1].add(v[i] - 1);
      adjLists[v[i] - 1].add(u[i] - 1);
    }

    int[] subtreeSizes = new int[N];
    search(subtreeSizes, adjLists, -1, 0);

    return N - adjLists[0].stream().mapToInt(adj -> subtreeSizes[adj]).max().getAsInt();
  }

  static void search(int[] subtreeSizes, List<Integer>[] adjLists, int parent, int node) {
    subtreeSizes[node] = 1;

    for (int adj : adjLists[node]) {
      if (adj != parent) {
        search(subtreeSizes, adjLists, node, adj);
        subtreeSizes[node] += subtreeSizes[adj];
      }
    }
  }
}