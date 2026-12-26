import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Pengguna extends Akun {
    private List<String> preferensiGenre;
    private List<Bacaan> daftarBacaan;
    private int targetHalaman;
    private LocalTime jadwalBaca;

    public Pengguna(String id, String nama, String password) {
        super(id, nama, password);
        this.preferensiGenre = new ArrayList<>();
        this.daftarBacaan = new ArrayList<>();
    }

    @Override
    public void tampilkanMenu() {
        System.out.println("Menu Pengguna (" + getNama() + "):");
        System.out.println("  1. Kelola daftar bacaan");
        System.out.println("  2. Catat aktivitas membaca");
        System.out.println("  3. Lihat progres dan statistik");
        System.out.println("  4. Minta rekomendasi buku");
        System.out.println("  5. Logout");
    }

    public void aturPreferensi(String genre) {
        if (genre != null && !genre.isBlank() && !preferensiGenre.contains(genre)) {
            preferensiGenre.add(genre);
        }
    }

    public List<String> getPreferensiGenre() {
        return preferensiGenre;
    }

    public void tambahBacaan(Buku buku) {
        for (Bacaan b : daftarBacaan) {
            if (b.getBuku() == buku) {
                return; // buku sudah ada di daftar
            }
        }
        daftarBacaan.add(new Bacaan(buku));
    }

    public void hapusBacaan(Buku buku) {
        daftarBacaan.removeIf(b -> b.getBuku() == buku);
    }

    public List<Bacaan> getDaftarBacaan() {
        return daftarBacaan;
    }

    public void aturTarget(int halaman) {
        if (halaman > 0) {
            targetHalaman = halaman;
        }
    }

    public void aturJadwal(LocalTime waktu) {
        jadwalBaca = waktu;
    }

    public void catatAktivitas(Bacaan bacaan, AktivitasBaca aktivitas) {
        if (daftarBacaan.contains(bacaan)) {
            bacaan.catatSesi(aktivitas);
        }
    }

    public String lihatProgres() {
        StringBuilder sb = new StringBuilder();
        sb.append("  Target: ").append(targetHalaman).append(" halaman per hari, jadwal membaca pukul ")
          .append(jadwalBaca).append(System.lineSeparator());
        for (Bacaan b : daftarBacaan) {
            sb.append(String.format("  - %s%n      progres %.1f%% (%s)%n",
                    b.getBuku().info(), b.hitungProgres(), b.getStatus()));
        }
        return sb.toString();
    }

    public String lihatStatistik() {
        int sesi = 0;
        int halaman = 0;
        int menit = 0;
        for (Bacaan b : daftarBacaan) {
            for (AktivitasBaca a : b.getRiwayat()) {
                sesi++;
                halaman += a.hitungHalaman();
                menit += a.getDurasiMenit();
            }
        }
        double rataRata = sesi == 0 ? 0 : (double) halaman / sesi;
        return String.format("  Frekuensi: %d sesi | Total: %d halaman | Durasi: %d menit%n  Rata-rata: %.1f halaman per sesi",
                sesi, halaman, menit, rataRata);
    }

    public List<Buku> mintaRekomendasi(IRekomendasi asisten, List<Buku> katalog) {
        if (!isLoginAktif()) {
            System.out.println("  Rekomendasi ditolak: silakan login terlebih dahulu.");
            return new ArrayList<>();
        }
        return asisten.rekomendasi(this, katalog);
    }
}
