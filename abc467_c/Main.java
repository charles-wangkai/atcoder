import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int M = sc.nextInt();
      int[] A = new int[N];
      for (int i = 0; i < A.length; ++i) {
        A[i] = sc.nextInt();
      }
      int[] B = new int[N - 1];
      for (int i = 0; i < B.length; ++i) {
        B[i] = sc.nextInt();
      }

      System.out.println(solve(A, B, M));
    }
  }

  static int solve(int[] A, int[] B, int M) {
    return Math.min(computeOperationNum(A, B, 0), computeOperationNum(A, B, 1));
  }

  static int computeOperationNum(int[] A, int[] B, int first) {
    int result = 0;
    int[] values = A.clone();
    if (values[0] != first) {
      values[0] = first;
      ++result;
    }
    for (int i = 0; i < B.length; ++i) {
      if ((values[i] ^ values[i + 1]) != B[i]) {
        values[i + 1] = 1 - values[i + 1];
        ++result;
      }
    }

    return result;
  }
}