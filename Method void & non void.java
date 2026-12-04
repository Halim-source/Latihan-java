public class lati {

static void garis() {
  System.out.println("===================");
}
  static void abc (String teks) {
    System.out.println("hallo "+teks);
  }
  
  static int tambah (int satu,int dua){
  int hasil =satu + dua;
  System.out.println(satu+"+"+dua+"="+hasil);
  return hasil;
  }

  
  public static void main(String[] args) {
    garis();
    System.out.println("halim kamu sebenarnya punya banyak potensi ");
    garis();
    abc("halim");
    abc("aslinah");
    tambah(10,10);
    tambah(10,500);
    
  }

  

  
}