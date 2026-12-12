import java.util.*;
public class dya{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

  int[] array ={10,20,30,40};

    int total =0;
    double rata = 0;
    for(int i = 0;i<array.length;i++){
      total += array[i];
    }
      rata = total/array.length;
    System.out.println("total:"+total);
    System.out.println("rata rata:"+rata);

    



    
  }
}