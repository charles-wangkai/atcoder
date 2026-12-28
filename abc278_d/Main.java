import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int[] A = new int[N];
      for (int i = 0; i < A.length; ++i) {
        A[i] = sc.nextInt();
      }
      int Q = sc.nextInt();
      sc.nextLine();
      String[] queries = new String[Q];
      for (int i = 0; i < queries.length; ++i) {
        queries[i] = sc.nextLine();
      }

      System.out.println(solve(A, queries));
    }
  }

  static String solve(int[] A, String[] queries) {
    int[] baseIndices = new int[A.length];
    Arrays.fill(baseIndices, -1);

    long[] deltas = Arrays.stream(A).asLongStream().toArray();

    int baseIndex = -1;
    int baseValue = 0;

    List<Long> result = new ArrayList<>();
    for (int i = 0; i < queries.length; ++i) {
      int[] fields = Arrays.stream(queries[i].split(" ")).mapToInt(Integer::parseInt).toArray();
      if (fields[0] == 1) {
        int x = fields[1];

        baseIndex = i;
        baseValue = x;
      } else {
        int pos = fields[1];

        if (baseIndices[pos - 1] != baseIndex) {
          deltas[pos - 1] = 0;
          baseIndices[pos - 1] = baseIndex;
        }

        if (fields[0] == 2) {
          int x = fields[2];

          deltas[pos - 1] += x;
        } else {
          result.add(baseValue + deltas[pos - 1]);
        }
      }
    }

    return result.stream().map(String::valueOf).collect(Collectors.joining("\n"));
  }
}