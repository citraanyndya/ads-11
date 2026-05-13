package tugasads11;
class QueueMahasiswa05 {
    Node05 head, tail;
    int size;

    public QueueMahasiswa05() {
        this.head = this.tail = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void enqueue(String nim, String nama) {
        Mahasiswa05 mhs = new Mahasiswa05(nim, nama);
        Node05 newNode05 = new Node05(mhs);
        
        if (isEmpty()) {
            head = tail = newNode05;
        } else {
            tail.next = newNode05;
            tail = newNode05;
        }
        size++;
        System.out.println(nama + " telah masuk antrean.");
    }

    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Antrean kosong!");
            return;
        }
        System.out.println("Memanggil antrean: " + head.data.nama + " (" + head.data.nim + ")");
        head = head.next;
        if (head == null) tail = null;
        size--;
    }

    public void peek() {
        if (!isEmpty()) {
            System.out.println("Paling depan: " + head.data.nama);
            System.out.println("Paling belakang: " + tail.data.nama);
        } else {
            System.out.println("Antrean kosong.");
        }
    }

    public void displaySize() {
        System.out.println("Jumlah Mahasiswa05 dalam antrean: " + size);
    }

    public void clear() {
        head = tail = null;
        size = 0;
        System.out.println("Antrean telah dikosongkan.");
    }
}
