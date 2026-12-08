import java.util.*;
public class Day {
  public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
    int a =sc.nextInt();
    
   if (a>=100000){
     // a*70 artinya a dikali harga sisa diskon
     // harga langsung dikali dgn diskon
    a = a*70/100;
     System.out.println(a);
     // kalau harga dikurang hasil harga*diskon/100
     //berarti diskon itu nilai diskonnya
     // a = a-(a*30/100);
    
   }else {
     System.out.println(a);
   }
    
    
  }
}