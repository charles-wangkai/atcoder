import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int A = sc.nextInt();
      int B = sc.nextInt();

      System.out.println(solve(A, B));
    }
  }

  static char solve(int A, int B) {
    return (A * 254 > B * 100) ? 'A' : 'B';
  }
}