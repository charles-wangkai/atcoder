import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int A = sc.nextInt();
      int B = sc.nextInt();

      System.out.println(solve(A, B) ? "Yes" : "No");
    }
  }

  static boolean solve(int A, int B) {
    return Integer.signum(A) == Integer.signum(B);
  }
}