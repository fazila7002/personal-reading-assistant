import java.util.ArrayList;
import java.util.List;

// Class Bacaan: satu buku yang ada di daftar bacaan pengguna, beserta progres dan riwayat sesinya.
public class Bacaan {
    // ASOSIASI: setiap Bacaan merujuk satu Buku.
    private Buku buku;
    private int halamanTerakhir;
    // KOMPOSISI: riwayat AktivitasBaca adalah bagian dari Bacaan.
    private List<AktivitasBaca> riwayat;

    public Bacaan(Buku buku) {
        this.buku = buku;
        this.halamanTerakhir = 0;
        this.riwayat = new ArrayList<>();
    }

    public Buku getBuku() {
        return buku;
    }

    public List<AktivitasBaca> getRiwayat() {
        return riwayat;
    }

    // Menyimpan sesi membaca dan memperbarui halaman terakhir yang dibaca.
    public void catatSesi(AktivitasBaca aktivitas) {
        if (aktivitas.getHalamanAkhir() <= buku.getJumlahHalaman()) {
            riwayat.add(aktivitas);
            halamanTerakhir = Math.max(halamanTerakhir, aktivitas.getHalamanAkhir());
        }
    }

    // Menghitung progres membaca dalam persen.
    public double hitungProgres() {
        return 100.0 * halamanTerakhir / buku.getJumlahHalaman();
    }

    // Menentukan status: belum dibaca, sedang dibaca, atau selesai.
    public String getStatus() {
        if (halamanTerakhir == 0) {
            return "belum dibaca";
        } else if (halamanTerakhir >= buku.getJumlahHalaman()) {
            return "selesai";
        }
        return "sedang dibaca";
    }
}
