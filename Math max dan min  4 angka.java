import java.util.*;
public class Lati {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    int a =sc.nextInt();
    int b =sc.nextInt();
    int c =sc.nextInt();
    int d =sc.nextInt();
    System.out.println("===========");
    
    int max =Math.max(Math.max(a,b),Math.max(c,d));
    int min =Math.min(Math.min(a,b),Math.min(c,d));
    
    System.out.println(max);
    System.out.println(min);
  }
}