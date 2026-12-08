import java.util.Arrays;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int M = sc.nextInt();
      int[] A = new int[N];
      for (int i = 0; i < A.length; ++i) {
        A[i] = sc.nextInt();
      }
      int[] X = new int[M];
      int[] Y = new int[M];
      for (int i = 0; i < M; ++i) {
        X[i] = sc.nextInt();
        Y[i] = sc.nextInt();
      }

      System.out.println(solve(A, X, Y));
    }
  }

  static String solve(int[] A, int[] X, int[] Y) {
    Set<Integer> uniforms = Arrays.stream(A).boxed().collect(Collectors.toSet());
    for (int i = 0; i < X.length; ++i) {
      uniforms.remove(X[i]);
      uniforms.add(Y[i]);
    }

    return uniforms.stream().sorted().map(String::valueOf).collect(Collectors.joining(" "));
  }
}