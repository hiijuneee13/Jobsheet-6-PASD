import java.util.Scanner;

public class MahasiswaDemo25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Jumlah Mahasiswa: ");
        int n = sc.nextInt();
        sc.nextLine();

        // array dinamis sesuai input
        MahasiswaBerprestasi25 list = new MahasiswaBerprestasi25(n);

        for (int i = 0; i < n; i++) {
            System.out.println("Data mahasiswa ke-" + (i + 1));

            System.out.print("NIM   : ");
            String nim = sc.nextLine();

            System.out.print("Nama  : ");
            String nama = sc.nextLine();

            System.out.print("Kelas : ");
            String kelas = sc.nextLine();

            System.out.print("IPK   : ");
            double ipk = sc.nextDouble();
            sc.nextLine();

            Mahasiswa25 m = new Mahasiswa25(nim, nama, kelas, ipk);
            list.tambah(m);

            System.out.println();
        }

        // WAJIB sorting ASC sebelum binary search
        list.selectionSort();

        System.out.println("---------------------------------");
        System.out.println("Pencarian data");
        System.out.println("---------------------------------");

        System.out.print("Masukkan IPK mahasiswa yang dicari : ");
        System.out.print("IPK : ");
        double cari = sc.nextDouble();

        System.out.println("---------------------------------");
        System.out.println("Menggunakan binary search");
        System.out.println("---------------------------------");

        int posisi2 = list.findBinarySearch(cari, 0, list.idx - 1);

        list.tampilPosisi(cari, posisi2);
        list.tampilDataSearch(cari, posisi2);
    }
}