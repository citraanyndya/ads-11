import java.util.Scanner;

public class LayananKRSMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianKRS antri = new AntrianKRS(10);
        int pilih;

        do {
            System.out.println("\n===== SISTEM ANTRIAN KRS DPA =====");
            System.out.println("1. Tambah Antrian Mahasiswa");
            System.out.println("2. Panggil Proses KRS (2 Mahasiswa)");
            System.out.println("3. Lihat Semua Antrian");
            System.out.println("4. Lihat 2 Terdepan");
            System.out.println("5. Lihat Antrian Terakhir");
            System.out.println("6. Statistik KRS & Target DPA");
            System.out.println("7. Kosongkan Antrian");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("NIM: "); String nim = sc.nextLine();
                    System.out.print("Nama: "); String nama = sc.nextLine();
                    System.out.print("Prodi: "); String prodi = sc.nextLine();
                    System.out.print("Kelas: "); String kelas = sc.nextLine();
                    antri.enqueue(new Mahasiswa(nim, nama, prodi, kelas));
                    break;
                case 2:
                    antri.panggilProsesKRS();
                    break;
                case 3:
                    antri.tampilkanSemua();
                    break;
                case 4:
                    antri.lihatDuaTerdepan();
                    break;
                case 5:
                    antri.lihatTerakhir();
                    break;
                case 6:
                    antri.cetakStatistik();
                    break;
                case 7:
                    antri.clear();
                    break;
            }
        } while (pilih != 0);
        sc.close();
    }
}