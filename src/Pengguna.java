import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

// Class Pengguna: akun pembaca yang mencatat bacaan dan meminta rekomendasi.
// INHERITANCE: Pengguna juga mewarisi Akun lewat kata "extends".
public class Pengguna extends Akun {
    private List<String> preferensiGenre;
    // KOMPOSISI: daftar Bacaan adalah bagian dari Pengguna.
    private List<Bacaan> daftarBacaan;
    private int targetHalaman;
    private LocalTime jadwalBaca;

    public Pengguna(String id, String nama, String password) {
        super(id, nama, password);
        this.preferensiGenre = new ArrayList<>();
        this.daftarBacaan = new ArrayList<>();
    }

    // POLYMORPHISM (overriding): menu Pengguna berbeda dengan menu Admin.
    @Override
    public void tampilkanMenu() {
        System.out.println("Menu Pengguna (" + getNama() + "):");
        System.out.println("  1. Kelola daftar bacaan");
        System.out.println("  2. Catat aktivitas membaca");
        System.out.println("  3. Lihat progres dan statistik");
        System.out.println("  4. Minta rekomendasi buku");
        System.out.println("  5. Logout");
    }

    // KF06: menyimpan genre favorit pengguna, dipakai untuk rekomendasi.
    public void aturPreferensi(String genre) {
        if (genre != null && !genre.isBlank() && !preferensiGenre.contains(genre)) {
            preferensiGenre.add(genre);
        }
    }

    public List<String> getPreferensiGenre() {
        return preferensiGenre;
    }

    // KF06: menambah buku ke daftar bacaan, buku yang sama tidak ditambah dua kali.
    public void tambahBacaan(Buku buku) {
        for (Bacaan b : daftarBacaan) {
            if (b.getBuku() == buku) {
                return; // buku sudah ada di daftar
            }
        }
        daftarBacaan.add(new Bacaan(buku));
    }

    // KF06: menghapus buku dari daftar bacaan.
    public void hapusBacaan(Buku buku) {
        daftarBacaan.removeIf(b -> b.getBuku() == buku);
    }

    public List<Bacaan> getDaftarBacaan() {
        return daftarBacaan;
    }

    // Menyimpan target halaman per hari.
    public void aturTarget(int halaman) {
        if (halaman > 0) {
            targetHalaman = halaman;
        }
    }

    // Menyimpan jam membaca.
    public void aturJadwal(LocalTime waktu) {
        jadwalBaca = waktu;
    }

    // KF03: mencatat satu sesi membaca ke buku yang ada di daftar bacaan.
    public void catatAktivitas(Bacaan bacaan, AktivitasBaca aktivitas) {
        if (daftarBacaan.contains(bacaan)) {
            bacaan.catatSesi(aktivitas);
        }
    }

    // KF04: menampilkan progres setiap buku dalam persen.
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

    // KF04: menghitung jumlah sesi, total halaman, durasi, dan rata-rata halaman per sesi.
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

    // KF08: meminta rekomendasi buku. Harus login dulu.
    // DEPENDENCY: Pengguna memakai interface IRekomendasi, tanpa perlu tahu cara menghitungnya.
    public List<Buku> mintaRekomendasi(IRekomendasi asisten, List<Buku> katalog) {
        if (!isLoginAktif()) {
            System.out.println("  Rekomendasi ditolak: silakan login terlebih dahulu.");
            return new ArrayList<>();
        }
        return asisten.rekomendasi(this, katalog);
    }
}
