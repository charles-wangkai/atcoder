import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int Q = sc.nextInt();
      int V = sc.nextInt();
      sc.nextLine();
      String[] queries = new String[Q];
      for (int i = 0; i < queries.length; ++i) {
        queries[i] = sc.nextLine();
      }

      System.out.println(solve(queries, V));
    }
  }

  static String solve(String[] queries, int V) {
    PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

    List<Integer> result = new ArrayList<>();
    for (String query : queries) {
      int[] fields = Arrays.stream(query.split(" ")).mapToInt(Integer::parseInt).toArray();
      if (fields[0] == 1) {
        int t = fields[1];
        int w = fields[2];

        pq.offer(w - t);
      } else {
        int t = fields[1];

        result.add(pq.isEmpty() ? -1 : Math.min(V, pq.poll() + t));
      }
    }

    return result.stream().map(String::valueOf).collect(Collectors.joining("\n"));
  }
}