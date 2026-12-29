import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int Q = sc.nextInt();
      String S = sc.next();
      String T = sc.next();
      int[] L = new int[Q];
      int[] R = new int[Q];
      for (int i = 0; i < Q; ++i) {
        L[i] = sc.nextInt();
        R[i] = sc.nextInt();
      }

      System.out.println(solve(L, R, S, T));
    }
  }

  static String solve(int[] L, int[] R, String S, String T) {
    int[] prefixCounts = new int[S.length() + 1];
    for (int i = 1; i < prefixCounts.length; ++i) {
      prefixCounts[i] = prefixCounts[i - 1] + (S.startsWith(T, i - 1) ? 1 : 0);
    }

    return IntStream.range(0, L.length)
        .mapToObj(i -> {
          int beginIndex = L[i] - 1;
          int endIndex = R[i] - T.length();

          return (beginIndex <= endIndex && prefixCounts[beginIndex] != prefixCounts[endIndex + 1])
              ? "Yes"
              : "No";
        })
        .collect(Collectors.joining("\n"));
  }
}