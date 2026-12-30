import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int A = sc.nextInt();
      int B = sc.nextInt();
      int X = sc.nextInt();
      int Y = sc.nextInt();

      System.out.println(solve(A, B, X, Y));
    }
  }

  static int solve(int A, int B, int X, int Y) {
    return A * X + B * Y;
  }
}