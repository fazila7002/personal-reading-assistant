import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Class AsistenBaca: menghitung dan memberi rekomendasi buku untuk pengguna.
// AsistenBaca menjalankan interface IRekomendasi lewat kata "implements" (realisasi interface).
public class AsistenBaca implements IRekomendasi {
    // ENCAPSULATION: bobot hanya bisa diubah lewat setBobotInteraksi(), nilainya harus 0 sampai 1.
    private double bobotInteraksi;

    public AsistenBaca() {
        this.bobotInteraksi = 0.5;
    }

    // KF05: dipakai Admin untuk mengatur seberapa besar pengaruh riwayat membaca.
    public void setBobotInteraksi(double bobot) {
        if (bobot >= 0 && bobot <= 1) {
            this.bobotInteraksi = bobot;
        }
    }

    // POLYMORPHISM: isi method rekomendasi() dari interface ditulis di sini.
    @Override
    public List<Buku> rekomendasi(Pengguna pengguna, List<Buku> katalog) {
        List<Buku> kandidat = new ArrayList<>();
        for (Buku buku : katalog) {
            boolean sudahAda = pengguna.getDaftarBacaan().stream()
                    .anyMatch(b -> b.getBuku() == buku);
            if (!sudahAda && hitungSkor(pengguna, buku) > 0) {
                kandidat.add(buku);
            }
        }
        kandidat.sort(Comparator.comparingDouble((Buku b) -> hitungSkor(pengguna, b)).reversed());
        return kandidat.size() > 3 ? kandidat.subList(0, 3) : kandidat;
    }

    // Menghitung skor satu buku. Method private, hanya dipakai di dalam class ini.
    // skor = kecocokan genre favorit + bobot x porsi durasi membaca pada genre yang sama
    private double hitungSkor(Pengguna pengguna, Buku buku) {
        double skor = pengguna.getPreferensiGenre().contains(buku.getGenre()) ? 1.0 : 0.0;
        int totalMenit = 0;
        int menitGenre = 0;
        for (Bacaan b : pengguna.getDaftarBacaan()) {
            for (AktivitasBaca a : b.getRiwayat()) {
                totalMenit += a.getDurasiMenit();
                if (b.getBuku().getGenre().equals(buku.getGenre())) {
                    menitGenre += a.getDurasiMenit();
                }
            }
        }
        if (totalMenit > 0) {
            skor += bobotInteraksi * menitGenre / totalMenit;
        }
        return skor;
    }
}
