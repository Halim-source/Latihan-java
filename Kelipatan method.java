import java.util.*;
public class Lati{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

   int a = sc.nextInt();
   int b = sc.nextInt();
   int c = sc.nextInt();
    
    lipat(a,b,c);
  }
  static void lipat (int a,int b, int c) {
    int hitung =0;
    for(int i =a;i<=b;i++){
      if(i%c==0) {
        System.out.print(i+" ");
        hitung++;
      }
    }
    if(hitung==0){
      System.out.print("kelipatan kosng");
    }
  }
}

    
    
  
