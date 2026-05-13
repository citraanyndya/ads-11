public class AntrianKRS {
    Mahasiswa[] data;
    int front, rear, size, max;
    int sudahKRS = 0;
    int targetDPA = 30;

    public AntrianKRS(int n) {
        max = n;
        data = new Mahasiswa[max];
        size = 0;
        front = 0;
        rear = -1;
    }

    public boolean isEmpty() { 
        return size == 0; 
    }
    public boolean isFull() { 
        return size == max; }

    public void enqueue(Mahasiswa mhs) {
        if (!isFull()) {
            rear = (rear + 1) % max;
            data[rear] = mhs;
            size++;
            System.out.println(mhs.nama + " berhasil masuk antrian.");
        } else {
            System.out.println("Antrian sudah penuh!");
        }
    }

    public void panggilProsesKRS() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
            return;
        }
 
        int jumlahDiproses = (size >= 2) ? 2 : 1;
        System.out.println("--- Memproses " + jumlahDiproses + " Mahasiswa ---");
        
        for (int i = 0; i < jumlahDiproses; i++) {
            Mahasiswa mhs = data[front];
            System.out.println("Mahasiswa dilayani: " + mhs.nama);
            front = (front + 1) % max;
            size--;
            sudahKRS++;
        }
    }

    public void tampilkanSemua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
        } else {
            System.out.println("Daftar Antrian Saat Ini:");
            for (int i = 0; i < size; i++) {
                data[(front + i) % max].tampilkanData();
            }
        }
    }

    public void lihatDuaTerdepan() {
        if (isEmpty()) {
            System.out.println("Antrian kosong.");
        } else {
            System.out.println("2 Antrian Terdepan:");
            data[front].tampilkanData();
            if (size >= 2) {
                data[(front + 1) % max].tampilkanData();
            }
        }
    }

    public void lihatTerakhir() {
        if (!isEmpty()) {
            System.out.println("Antrian Paling Akhir:");
            data[rear].tampilkanData();
        } else {
            System.out.println("Antrian kosong.");
        }
    }

    public void cetakStatistik() {
        System.out.println("Jumlah mahasiswa di antrian: " + size);
        System.out.println("Jumlah sudah proses KRS: " + sudahKRS);
        System.out.println("Sisa target DPA (Belum KRS): " + (targetDPA - sudahKRS));
    }

    public void clear() {
        front = 0;
        rear = -1;
        size = 0;
        System.out.println("Antrian berhasil dikosongkan.");
    }
}