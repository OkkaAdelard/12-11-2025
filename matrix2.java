import java.util.Scanner;

public class matrix2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan jumlah baris dalam matriks (Horizontal) = ");
        int baris = input.nextInt();
        System.out.println("Masukkan jumlah kolom dalam matriks (Vertikal) = ");
        int kolom = input.nextInt();

        int matriksA[][] = new int[baris][kolom];
        int matriksB[][] = new int [baris][kolom];
        int hasil[][]= new int [baris][kolom];

        System.out.println("Masukkan nilai pada Matriks A = ");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Nilai ke [" + i + "][" + j + "] = ");
                matriksA[i][j] = input.nextInt();
            }
        }

        System.out.println("Matriks A:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(matriksA[i][j] + " ");
            }
            System.out.println();
        }

                System.out.println("Masukkan nilai pada Matriks B = ");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Nilai ke [" + i + "][" + j + "] = ");
                matriksB[i][j] = input.nextInt();
            }
        }

        System.out.println("Matriks B:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(matriksB[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Hasil Matris A + Matris B = ");
        for (int i = 0; i<baris;i++){
            for (int j=0;j<kolom;j++);{
        }
        System.out.println();
    }
        System.out.println("Hasil Matris A + Matris B = ");
        for (int i = 0; i<baris;i++){
            for (int j=0;j<kolom;j++);{
                System.out.print(hasil[baris][kolom] = (matriksA[baris][kolom]+matriksB[baris][kolom]);+" ");
        }
        System.out.println();
    }

    }
}
