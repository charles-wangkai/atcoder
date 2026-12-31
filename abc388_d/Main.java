import java.util.Arrays;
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

      System.out.println(solve(A));
    }
  }

  static String solve(int[] A) {
    int N = A.length;

    int[] result = new int[N];
    int[] deltas = new int[N + 1];
    int diff = 0;
    for (int i = 0; i < result.length; ++i) {
      diff += deltas[i];

      int stoneNum = A[i] + diff;
      int given = Math.min(stoneNum, N - 1 - i);

      ++deltas[i + 1];
      --deltas[i + 1 + given];

      result[i] = stoneNum - given;
    }

    return Arrays.stream(result).mapToObj(String::valueOf).collect(Collectors.joining(" "));
  }
}