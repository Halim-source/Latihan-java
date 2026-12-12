import java.util.*;
public class dya{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

  int[] array = new int[5];
  System.out.print("masukkan elemen:");
    for(int i =0;i<array.length;i++){
  array[i] = sc.nextInt();
    }

for(int i =0;i<array.length;i++){
  System.out.print(array[i]+" ");
}
    
  int maks =array[0];
    int min = array[0];
    for(int i =0;i<array.length;i++){
      if(array[i]>maks){
    maks = array[i];
      }
      if (array[i]<min){
        min = array[i];
      }
    }
    System.out.println();

      System.out.println("maks"+maks);
      System.out.println("minim"+min);
    



    
  }
}