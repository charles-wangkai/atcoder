import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int Ax = sc.nextInt();
      int Ay = sc.nextInt();
      int Bx = sc.nextInt();
      int By = sc.nextInt();
      int Cx = sc.nextInt();
      int Cy = sc.nextInt();
      int Dx = sc.nextInt();
      int Dy = sc.nextInt();

      System.out.println(solve(Ax, Ay, Bx, By, Cx, Cy, Dx, Dy) ? "Yes" : "No");
    }
  }

  static boolean solve(int Ax, int Ay, int Bx, int By, int Cx, int Cy, int Dx, int Dy) {
    return computeCrossProduct(Ax, Ay, Bx, By, Cx, Cy) > 0
        && computeCrossProduct(Bx, By, Cx, Cy, Dx, Dy) > 0
        && computeCrossProduct(Cx, Cy, Dx, Dy, Ax, Ay) > 0
        && computeCrossProduct(Dx, Dy, Ax, Ay, Bx, By) > 0;
  }

  static int computeCrossProduct(int x1, int y1, int x2, int y2, int x3, int y3) {
    return (x2 - x1) * (y3 - y1) - (y2 - y1) * (x3 - x1);
  }
}