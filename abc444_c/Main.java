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

      System.out.println(solve(A));
    }
  }

  static String solve(int[] A) {
    Arrays.sort(A);

    int endIndex = A.length - 1;
    while (endIndex != -1 && A[endIndex] == A[A.length - 1]) {
      --endIndex;
    }

    List<Integer> result = new ArrayList<>();
    Integer sum = check(A, 0, endIndex);
    if (sum != null && (sum == -1 || sum == A[A.length - 1])) {
      result.add(A[A.length - 1]);
    }

    if (check(A, 0, A.length - 1) != null) {
      result.add(A[0] + A[A.length - 1]);
    }

    return result.stream().map(String::valueOf).collect(Collectors.joining(" "));
  }

  static Integer check(int[] A, int beginIndex, int endIndex) {
    int length = endIndex - beginIndex + 1;
    if (length == 0) {
      return -1;
    }
    if (length % 2 == 1) {
      return null;
    }

    int sum = A[beginIndex] + A[endIndex];
    for (int i = beginIndex, j = endIndex; i < j; ++i, --j) {
      if (A[i] + A[j] != sum) {
        return null;
      }
    }

    return sum;
  }
}