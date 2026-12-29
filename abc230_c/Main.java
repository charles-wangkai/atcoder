import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      long N = sc.nextLong();
      long A = sc.nextLong();
      long B = sc.nextLong();
      long P = sc.nextLong();
      long Q = sc.nextLong();
      long R = sc.nextLong();
      long S = sc.nextLong();

      System.out.println(solve(N, A, B, P, Q, R, S));
    }
  }

  static String solve(long N, long A, long B, long P, long Q, long R, long S) {
    char[][] result = new char[(int) (Q - P + 1)][(int) (S - R + 1)];
    for (int r = 0; r < result.length; ++r) {
      Arrays.fill(result[r], '.');

      long x = P + r;
      long delta = Math.abs(x - A);
      for (long y : new long[] {B - delta, B + delta}) {
        long c = y - R;
        if (c >= 0 && c < result[r].length) {
          result[r][(int) c] = '#';
        }
      }
    }

    return Arrays.stream(result).map(String::valueOf).collect(Collectors.joining("\n"));
  }
}