import java.util.*;
public class Day95 {
  static int plus (int a,int b) {
    int hasil =a + b;
    System.out.println(a+"+"+b+":"+hasil);
    return hasil;
  }
  static int mines (int a,int b) {
    int hasil = a - b;
    System.out.println(a+"-"+b+":"+hasil);
    return hasil;
  }
  static int kali (int a,int b) {
    int hasil = a * b;
    System.out.println(a+"*"+b+":"+hasil);
    return hasil;
  }
  static double bagi (int a,int b) {
    double hasil = (double) a /  b;
    System.out.printf("%d+%d:%.2f",a,b,hasil);
    return hasil;
  }
 
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("enter angka 1:");
    int satu =sc.nextInt();
    System.out.print("enter angka 2:");
    int dua =sc.nextInt();
    
    plus(satu,dua);
    mines(satu,dua);
    kali(satu,dua);
    bagi(satu,dua);
  }
}