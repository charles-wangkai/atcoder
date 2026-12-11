import java.util.Arrays;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int K = sc.nextInt();
      int[] A = new int[N];
      for (int i = 0; i < A.length; ++i) {
        A[i] = sc.nextInt();
      }

      System.out.println(solve(A, K) ? "Yes" : "No");
    }
  }

  static boolean solve(int[] A, int K) {
    int[] sorted = Arrays.stream(A).sorted().toArray();

    return computeLeftNum(A, sorted) + computeRightNum(A, sorted) + K >= A.length;
  }

  static int computeLeftNum(int[] A, int[] sorted) {
    int index = -1;
    while (index != A.length - 1 && A[index + 1] == sorted[index + 1]) {
      ++index;
    }

    return index + 1;
  }

  static int computeRightNum(int[] A, int[] sorted) {
    int index = A.length;
    while (index != 0 && A[index - 1] == sorted[index - 1]) {
      --index;
    }

    return A.length - index;
  }
}