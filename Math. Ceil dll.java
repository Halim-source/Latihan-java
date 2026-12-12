public class KasusPembulatan {
    public static void main(String[] args) {
        // 1. Kasus Math.ceil(): Menghitung jumlah mobil (kapasitas 4 orang/mobil)
        int total = 10;
        int kapasi = 4;
      double mobil = (double) total / kapasi ;
      int mobil1 =(int) Math.ceil(mobil);
        // 10 / 4 = 2.5 -> butuh 3 mobil agar semua terangkut
    
        System.out.println("Mobil dibutuhkan: " + mobil1); // Output: 3

        // 2. Kasus Math.floor(): Menghitung poin belanja (1 poin tiap kelipatan Rp50.000)
        double totalBelanja = 145000;
        // 145000 / 50000 = 2.9 -> tetap dapat 2 poin karena belum genap 150.000
        int poinDidapat = (int) Math.floor(totalBelanja / 50000);
        System.out.println("Poin didapat: " + poinDidapat); // Output: 2

        // 3. Kasus Math.round(): Menghitung nilai akhir rata-rata
        double rataRata = 84.6;
        // 84.6 mendekati 85
        long nilaiRapor = Math.round(rataRata);
        System.out.println("Nilai rapor: " + nilaiRapor); // Output: 85
    }
}
