import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      String S = sc.next();
      String T = sc.next();
      String U = sc.next();

      System.out.println(solve(S, T, U) ? "Yes" : "No");
    }
  }

  static boolean solve(String S, String T, String U) {
    return S.indexOf(U.charAt(0)) != -1 && T.indexOf(U.charAt(1)) != -1;
  }
}