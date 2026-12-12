import java.util.*;
public class dya {
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

   int [] array = new int [5];

     System.out.print("enter nilai array:");
   for(int i =0;i<array.length;i++){
     array[i] =sc.nextInt();
   }
   System.out.print("angka yg mau dicari:");
   int cari =sc.nextInt();
   for(int i =0;i<array.length;i++){
     if(array[i]==(cari)){
       
   System.out.println("angka yg dicari:"+cari+",ada pada indeks:"+i);
       
     }
   }
        
    }
}
