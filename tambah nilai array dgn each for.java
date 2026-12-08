public class Day {
  public static void main(String[] args) {
    
int[] angka = {10, 20, 30};
int total = 0;

for (int x : angka) {
  total += x; // Menjumlahkan setiap elemen, bukan menampilkan
}
System.out.println("Total: " + total); // Output: 60
    
  }
}