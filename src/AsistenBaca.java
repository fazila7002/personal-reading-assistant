import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AsistenBaca implements IRekomendasi {
    private double bobotInteraksi;

    public AsistenBaca() {
        this.bobotInteraksi = 0.5;
    }

    public void setBobotInteraksi(double bobot) {
        if (bobot >= 0 && bobot <= 1) {
            this.bobotInteraksi = bobot;
        }
    }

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
