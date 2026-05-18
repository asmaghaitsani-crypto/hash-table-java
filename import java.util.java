import java.util.HashMap;
import java.util.Map;

class Mahasiswa {
    private String nim;
    private String nama;
    private double ipk;

    public Mahasiswa(String nim, String nama, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.ipk = ipk;
    }

    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public double getIpk() { return ipk; }

    @Override
    public String toString() {
        return nama + ", IPK " + ipk;
    }
}

class HashTableManajemenMahasiswa {
    private HashMap<String, Mahasiswa> tabelMahasiswa;

    public HashTableManajemenMahasiswa() {
        tabelMahasiswa = new HashMap<>();
    }

    public void tambahMahasiswa(Mahasiswa mhs) {
        tabelMahasiswa.put(mhs.getNim(), mhs);
        System.out.println("Tambah Mahasiswa: NIM " + mhs.getNim() + ", Nama: " + mhs.getNama() + ", IPK: " + mhs.getIpk());
    }

    public void cariMahasiswa(String nim) {
        if (tabelMahasiswa.containsKey(nim)) {
            Mahasiswa mhs = tabelMahasiswa.get(nim);
            System.out.println("Cari Mahasiswa dengan NIM " + nim + ": Ditemukan - " + mhs.toString());
        } else {
            System.out.println("Cari Mahasiswa dengan NIM " + nim + ": Tidak Ditemukan.");
        }
    }

    public void hapusMahasiswa(String nim) {
        if (tabelMahasiswa.containsKey(nim)) {
            Mahasiswa mhs = tabelMahasiswa.remove(nim);
            System.out.println("Hapus Mahasiswa: Data " + mhs.getNama() + " (NIM: " + nim + ") berhasil dihapus.");
        } else {
            System.out.println("Hapus Mahasiswa: NIM " + nim + " tidak ditemukan.");
        }
    }
}

public class MainAplikasi {
    public static void main(String[] args) {
        HashTableManajemenMahasiswa sistem = new HashTableManajemenMahasiswa();
        
        System.out.println("=== INISIALISASI DATA ===");
        sistem.tambahMahasiswa(new Mahasiswa("2902746696", "Hansen Gani", 3.85));
        sistem.tambahMahasiswa(new Mahasiswa("12345", "Andi", 3.75));
        sistem.tambahMahasiswa(new Mahasiswa("12346", "Budi", 3.40));
        sistem.tambahMahasiswa(new Mahasiswa("12347", "Citra", 3.90));
        sistem.tambahMahasiswa(new Mahasiswa("12348", "Dewi", 3.65));
        sistem.tambahMahasiswa(new Mahasiswa("12349", "Eko", 3.20));
        sistem.tambahMahasiswa(new Mahasiswa("12350", "Fajar", 3.80));
        sistem.tambahMahasiswa(new Mahasiswa("12351", "Gita", 3.55));
        sistem.tambahMahasiswa(new Mahasiswa("12352", "Hadi", 3.10));
        sistem.tambahMahasiswa(new Mahasiswa("12353", "Intan", 3.95));
        sistem.tambahMahasiswa(new Mahasiswa("12354", "Joko", 3.45));

        System.out.println("\n=== PENGUJIAN PENCARIAN ===");
        sistem.cariMahasiswa("12345");
        sistem.cariMahasiswa("2902746696");
        sistem.cariMahasiswa("99999");

        System.out.println("\n=== PENGUJIAN PENGHAPUSAN ===");
        sistem.hapusMahasiswa("12346"); 
        sistem.cariMahasiswa("12346"); 
    }
}