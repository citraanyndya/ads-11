package tugasads11;

import java.util.Scanner;

public class LayananMahasiswa {
    public static void main(String[] args) {
        QueueMahasiswa05 antrean = new QueueMahasiswa05();
        Scanner sc = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("LAYANAN UNIT KEMAHASISWAAN");
            System.out.println("1. Tambah Antrean");
            System.out.println("2. Panggil Antrean");
            System.out.println("3. Cek Antrean Depan & Belakang");
            System.out.println("4. Cek Jumlah Antrean");
            System.out.println("5. Kosongkan Antrean");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine(); 

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan NIM: ");
                    String nim = sc.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String nama = sc.nextLine();
                    antrean.enqueue(nim, nama);
                    break;

                case 2:
                    antrean.dequeue();
                    break;

                case 3:
                    antrean.peek();
                    break;

                case 4:
                    antrean.displaySize();
                    break;
                    
                case 5:
                    antrean.clear();
                    break;
            }
        } while (pilih != 6);
    }
}
