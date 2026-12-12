import java.util.*;
public class dya {
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

   int [] array = new int [5];

     System.out.print("enter nilai array:");
   for(int i =0;i<array.length;i++){
     array[i] =sc.nextInt();
   }

   System.out.print("hasil:");
   for(int i=0;i<array.length;i++){
     System.out.print(array[i]+" ");
   }
   System.out.println();
System.out.print("enter indeks yg mau diganti:");
     int hapus =sc.nextInt();
   System.out.print("enter nilai baru:");
   int baru =sc.nextInt();
   
     array[hapus] = baru;
   
   System.out.print("hasil baru:");
   for(int i=0;i<array.length;i++){
     System.out.print(array[i]+" ");
     
    }
}
}