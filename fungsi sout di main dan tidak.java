public class Dh {
  public static void main(String[] args) {
    // main yang mengatur pencetakan (sout)
    System.out.println(teks("halim")); 
    
    // Keuntungan: hasilnya juga bisa disimpan ke variabel dulu
    String pesan = teks("budi");
    System.out.println(pesan + ", apa kabar?");
    //hello tetap ikut karna
    //dalam method teks
    String pesan2 =teks("udin");
   System.out.println(pesan2 +", apa kabar?");
    
  }

  // Method fokus merangkai teks saja (menggunakan return)
  private static String teks(String a) {
    return "hello " + a;
  }
}
