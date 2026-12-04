public class Method{


  public static void main(String[] args) {
  int x,y,z,a;
    x = 5;
    a =10;
    y =angka (x,a);
    z =angka1 (a,x);
    System.out.println(y);
    System.out.println(z);
  }

  
static int angka(int abc,int bcd){
  int hasil =abc * abc +bcd;
return hasil;
}
  static int angka1(int abc,int bcd){
  int hasil =abc + abc +bcd;
return hasil;
  }
  

  
}