import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int X = sc.nextInt();
      int[] A = new int[N];
      int[] B = new int[N];
      for (int i = 0; i < N; ++i) {
        A[i] = sc.nextInt();
        B[i] = sc.nextInt();
      }

      System.out.println(solve(A, B, X) ? "Yes" : "No");
    }
  }

  static boolean solve(int[] A, int[] B, int X) {
    boolean[] dp = new boolean[X + 1];
    dp[0] = true;

    for (int i = 0; i < A.length; ++i) {
      for (int j = 0; j < B[i]; ++j) {
        for (int k = dp.length - 1; k >= A[i]; --k) {
          dp[k] |= dp[k - A[i]];
        }
      }
    }

    return dp[dp.length - 1];
  }
}