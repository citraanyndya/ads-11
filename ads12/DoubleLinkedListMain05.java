package ads12;
import java.util.Scanner;

public class DoubleLinkedListMain05 {
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        DoubleLinkedList05 list = new DoubleLinkedList05();
        int pilihan;
    
    do {
        System.out.println("\n====MENU DOUBLE LINKED LIST ====");
        System.out.println("1. Tambah Data di Awal");
        System.out.println("2. Tambah Data di Akhir");
        System.out.println("3. Sisipkan Data di Tengah (Setelah NIM)");
        System.out.println("4. Hapus Data di Awal");
        System.out.println("5. Hapus Data di Akhir");
        System.out.println("6. Tampilkan Data");
        System.out.println("0. Keluar");
        System.out.print("Pilih Menu : ");
        pilihan = scan.nextInt();
        scan.nextLine();
    

    switch (pilihan) {
        case 1 :
            Mahasiswa05 mhsAwal = inputMahasiswa05(scan);
            list.addFirst(mhsAwal);
            break;
        case 2 :
            Mahasiswa05 mhsAkhir = inputMahasiswa05(scan);
            list.addLast(mhsAkhir);
            break;
        case 3 :
            System.out.print("Masukkan NIM yang dicari : ");
            String keyNim = scan.nextLine();
            System.out.println("Masukkan Data Baru : ");
            Mahasiswa05 dataBaru = inputMahasiswa05(scan);
            list.insertAfter(keyNim, dataBaru);
            break;
        case 4 :
           list.removeFirst();
            break;
        case 5 :
            list.removeLast();
            break;
        case 6 :
            list.print();
            break;
        case 0 :
            System.out.println("Program Selesai.");
            break;
        default :
            System.out.println("Menu Tidak Valid.");
    }
    } while (pilihan != 0);
    scan.close();
}

    public static Mahasiswa05 inputMahasiswa05 (Scanner scan) {
        System.out.print("Masukkan NIM   : ");
        String nim = scan.nextLine();
        System.out.print("Masukkan Nama  : ");
        String nama = scan.nextLine();
        System.out.print("Masukkan Kelas : ");
        String kelas = scan.nextLine();
        System.out.print("Masukkan IPK   : ");
        double ipk = scan.nextDouble();
        scan.nextLine();
        return new Mahasiswa05(nim, nama, kelas, ipk);
    }
}
