import java.util.*;
public class Lati1 {
  public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
int a =sc.nextInt();
    
 int total =0;
    for(int i =1;i<=a;i++) {
      int harga = sc.nextInt();
      total +=harga;
    }
    if (total>=100000) {
      int diskon = total*10/100;
      double totalbayar =(double) total-diskon;
      System.out.print("totl ="+totalbayar);
    }else{
      System.out.print(total);
    }
   
    }
  }
