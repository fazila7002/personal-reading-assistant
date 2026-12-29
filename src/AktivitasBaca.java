import java.time.LocalDate;

// Class AktivitasBaca: satu sesi membaca (tanggal, halaman awal, halaman akhir, durasi).
// ENCAPSULATION: atributnya private.
public class AktivitasBaca {
    private LocalDate tanggal;
    private int halamanAwal;
    private int halamanAkhir;
    private int durasiMenit;

    public AktivitasBaca(LocalDate tanggal, int awal, int akhir, int durasi) {
        // Validasi: sesi yang tidak masuk akal ditolak.
        if (awal < 0 || akhir < awal || durasi <= 0) {
            throw new IllegalArgumentException("Data sesi membaca tidak valid");
        }
        this.tanggal = tanggal;
        this.halamanAwal = awal;
        this.halamanAkhir = akhir;
        this.durasiMenit = durasi;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public int getHalamanAkhir() {
        return halamanAkhir;
    }

    public int getDurasiMenit() {
        return durasiMenit;
    }

    // Menghitung jumlah halaman yang dibaca dalam satu sesi.
    public int hitungHalaman() {
        return halamanAkhir - halamanAwal;
    }
}
