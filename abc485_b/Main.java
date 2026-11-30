import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int M = sc.nextInt();
      char[][] S = new char[N][M];
      for (int r = 0; r < N; ++r) {
        String line = sc.next();
        for (int c = 0; c < M; ++c) {
          S[r][c] = line.charAt(c);
        }
      }

      System.out.println(solve(S));
    }
  }

  static String solve(char[][] S) {
    int N = S.length;
    int M = S[0].length;

    for (int r = 0; r < N; ++r) {
      int r_ = r;
      if (IntStream.range(0, M).allMatch(c -> S[r_][c] == 'x')) {
        return "Faucet %d".formatted(r + 1);
      }
    }

    for (int c = 0; ; ++c) {
      int c_ = c;
      if (IntStream.range(0, N).allMatch(r -> S[r][c_] == 'x')) {
        return "Drain %d".formatted(c + 1);
      }
    }
  }
}