import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int[][] a = new int[N][N];
      for (int i = 0; i < N; ++i) {
        for (int j = 0; j < N; ++j) {
          a[i][j] = sc.nextInt();
        }
      }

      System.out.println(solve(a));
    }
  }

  static long solve(int[][] a) {
    int N = a.length;

    long[] scores = IntStream.range(0, 1 << N).mapToLong(mask -> computeScore(a, mask)).toArray();

    long[] dp = new long[1 << N];
    for (int mask = 0; mask < dp.length; ++mask) {
      int sub = mask;
      do {
        dp[mask] = Math.max(dp[mask], dp[sub] + scores[mask - sub]);

        sub = (sub - 1) & mask;
      } while (sub != mask);
    }

    return dp[dp.length - 1];
  }

  static long computeScore(int[][] a, int mask) {
    int N = a.length;

    long result = 0;
    for (int i = 0; i < N; ++i) {
      for (int j = i + 1; j < N; ++j) {
        if (((mask >> i) & 1) == 1 && ((mask >> j) & 1) == 1) {
          result += a[i][j];
        }
      }
    }

    return result;
  }
}