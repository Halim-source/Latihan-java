import java.util.*;
public class Rekursif {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("enter angka:");
    int angka =sc.nextInt();
    contoh(angka);
  }
  private static void contoh (int satu) {
    System.out.println("nilai:"+satu);
    if(satu<1) {
      return;
    }
      satu--;
    contoh(satu);
    
  }
}