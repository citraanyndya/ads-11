package ads11;

class Mahasiswa05 {
    String nim;
    String nama;
    String kelas;
    double ipk;

    public Mahasiswa05() {
        
    }

    public Mahasiswa05 (String nm, String name, String kls, double ip) {
        nim = nm;
        nama = name;
        kelas = kls;
        ipk = ip;
    }

    public void tampilInformasi() {
        System.out.println(nama + "\t\t\t" + nim + "\t\t\t" + kelas + "\t\t\t" + ipk);
    }
}

