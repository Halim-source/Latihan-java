public class PapanCatur {
    public static void main(String[] args) {
        int ukuran = 8;

        for (int i = ; i < ukuran; i++) {
            for (int j = 0; j < ukuran; j++) {
                if ((i + j )% 2 == 0) {
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
}
