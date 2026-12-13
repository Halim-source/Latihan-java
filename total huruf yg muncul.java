import java.util.*;
public class dy{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("enter teks:");
    String teks = sc.nextLine();
    System.out.print("huruf yg mau dicari");
    char cari = sc.next().charAt(0);
   int total =0;
    for (int i =0;i<teks.length();i++){
      if(cari==teks.charAt(i)){
        total ++;
      }
    }
    System.out.print(total);
  }
}