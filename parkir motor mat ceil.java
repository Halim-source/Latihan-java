import java.util.*;
public class Lati{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);


    System.out.print("1.motor/2.mobil:");
    int jenis = sc.nextInt();

   System.out.print("lama parkir(jam):");
    double jam =sc.nextDouble();
    jam = Math.ceil(jam);

    int motor =2000;
    int mobil =5000;
  double total =0;
    if (jenis == 1) {
      total = jam * motor;
      if (jam > 5) {
        total -= 3000;
      }
      System.out.println("motor: Rp" + total);
    } 
    if (jenis == 2) {
      total = jam * mobil;
      if (jam > 5) {
        total -= 3000;
      }
      System.out.println("mobil: Rp" + total);
    } 
  }
}

    
    
  
