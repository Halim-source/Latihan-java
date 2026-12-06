import java.util.*;
public class Dh{
  public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
    
    System.out.print("enter nama");
    String nama =sc.nextLine();
    System.out.print("enter kota");
    String kota =sc.nextLine();
    
    //sout dibutuhkan agar 
    //teks di method tampil
   System.out.print(kenal(nama,kota)); 
    
    
  }
  // sout dibutuhkan dalam main
  //karna dibawah ini hanya template teks
  //method non void harus ada return
  private static String kenal (String nama,String kota){
  return "Nama saya "+nama+" dari "+kota;
}

    
    
  }
