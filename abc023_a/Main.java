import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int X = sc.nextInt();

      System.out.println(solve(X));
    }
  }

  static int solve(int X) {
    return X / 10 + X % 10;
  }
}