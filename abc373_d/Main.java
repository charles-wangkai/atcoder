import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int M = sc.nextInt();
      int[] u = new int[M];
      int[] v = new int[M];
      int[] w = new int[M];
      for (int i = 0; i < M; ++i) {
        u[i] = sc.nextInt();
        v[i] = sc.nextInt();
        w[i] = sc.nextInt();
      }

      System.out.println(solve(N, u, v, w));
    }
  }

  static String solve(int N, int[] u, int[] v, int[] w) {
    int M = u.length;

    @SuppressWarnings("unchecked")
    List<Integer>[] edgeLists = new List[N];
    for (int i = 0; i < edgeLists.length; ++i) {
      edgeLists[i] = new ArrayList<>();
    }
    for (int i = 0; i < M; ++i) {
      edgeLists[u[i] - 1].add(i);
      edgeLists[v[i] - 1].add(i);
    }

    Long[] values = new Long[N];
    for (int i = 0; i < values.length; ++i) {
      if (values[i] == null) {
        fill(u, v, w, edgeLists, values, i, 0);
      }
    }

    return Arrays.stream(values).map(String::valueOf).collect(Collectors.joining(" "));
  }

  static void fill(
      int[] u, int[] v, int[] w, List<Integer>[] edgeLists, Long[] values, int node, long value) {
    values[node] = value;

    for (int edge : edgeLists[node]) {
      int adjNode;
      long adjValue;
      if (u[edge] - 1 == node) {
        adjNode = v[edge] - 1;
        adjValue = value + w[edge];
      } else {
        adjNode = u[edge] - 1;
        adjValue = value - w[edge];
      }

      if (values[adjNode] == null) {
        fill(u, v, w, edgeLists, values, adjNode, adjValue);
      }
    }
  }
}