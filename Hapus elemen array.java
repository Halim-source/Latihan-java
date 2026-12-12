import java.util.*;

public class dya {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array = new int[5];

        System.out.print("enter nilai array: ");
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }

        System.out.print("hasil: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        System.out.print("enter indeks yg mau dihapus: ");
        int hapus = sc.nextInt();

        
            // 1. Geser elemen dari kanan ke kiri mulai dari indeks 'hapus'
            for (int i = hapus; i < array.length - 1; i++) {
                array[i] = array[i + 1];
            }
            // 2. Kosongkan elemen paling belakang
          

            System.out.print("hasil setelah dihapus: ");
            for (int i = 0; i < array.length-1; i++) {
                System.out.print(array[i] + " ");
            }
        
    }
}
