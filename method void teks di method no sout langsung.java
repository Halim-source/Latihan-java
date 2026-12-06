import java.util.*;
public class Dh{
  public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
    
    System.out.print("enter nama");
    String a =sc.nextLine();
    System.out.print("enter kota");
    String b =sc.nextLine();
    
    //sout dibutuhkan agar 
    //teks di method tampil
   System.out.print(kenal(a,b)); 
    
    
  }
  // sout dibutuhkan dalam main
  //karna dibawah ini hanya template teks
  //method non void harus ada return
  private static String kenal (String nama,String kota){
  return "Nama saya "+nama+" dari "+kota;
}

    
    
  }
