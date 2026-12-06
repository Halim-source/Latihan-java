import java.util.*;
public class lati {
  public static void main(String[] args) {
    // kotak
    for (int i =1;i<=9;i++){
      for(int j =1;j<=9;j++){
        System.out.print(j+" ");
      }
      System.out.println();
    }
    

    System.out.println();
    // rata kiri
    for (int i =1;i<=9;i++){
      for(int j =1;j<=9;j++){
        
        System.out.print(j+" ");
        
        if (i==j) {
          break;
          
        }
      }
      System.out.println();
    }

    
    System.out.println();
    // rata atas rata kanan
    for (int i =1;i<=9;i++){
      for(int j =1;j<=9;j++){
        
        
        if (j>=i) {
        System.out.print(j+" ");
          
        }else {
          System.out.print("  ");
        }
          
      }
      System.out.println();
    }
    
      System.out.println();
    //rata kiri dan atas
    for (int i =1;i<=9;i++){
      for(int j =1;j<=9;j++){
        System.out.print(j+" ");
        
        if (i+j==10 ) {
          break;
          
          
        }
      }
      System.out.println();
    }

    // rata kanan
    for (int i =1;i<=9;i++){
      for(int j =1;j<=9;j++){
        
        
        if (i+j>9) {
          
          System.out.print(j+" ");
        }else {
          System.out.print("  ");
        }
     }
      System.out.println();
  }
    
}
}