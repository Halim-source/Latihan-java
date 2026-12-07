import java.util.*;

public class Lati {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();
    int d = sc.nextInt();
    int e = sc.nextInt();
    System.out.println("===========");
    
    // Bungkus (b,c) dan (d,e) ke dalam satu Math.max / Math.min agar terhitung 1 argumen
    int max = Math.max(a, Math.max(Math.max(b, c), Math.max(d, e)));
    int min = Math.min(a, Math.min(Math.min(b, c), Math.min(d, e)));
    
    System.out.println(max);
    System.out.println(min);
  }
}
