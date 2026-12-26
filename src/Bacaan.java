import java.util.ArrayList;
import java.util.List;

public class Bacaan {
    private Buku buku;
    private int halamanTerakhir;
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

    public void catatSesi(AktivitasBaca aktivitas) {
        if (aktivitas.getHalamanAkhir() <= buku.getJumlahHalaman()) {
            riwayat.add(aktivitas);
            halamanTerakhir = Math.max(halamanTerakhir, aktivitas.getHalamanAkhir());
        }
    }

    public double hitungProgres() {
        return 100.0 * halamanTerakhir / buku.getJumlahHalaman();
    }

    public String getStatus() {
        if (halamanTerakhir == 0) {
            return "belum dibaca";
        } else if (halamanTerakhir >= buku.getJumlahHalaman()) {
            return "selesai";
        }
        return "sedang dibaca";
    }
}
