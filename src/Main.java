import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

// Class Main: menjalankan skenario uji coba semua kebutuhan fungsional (KF01 sampai KF08)
// dengan data contoh, lalu menampilkan hasilnya di terminal.
public class Main {

    public static void main(String[] args) {
        List<Buku> katalog = new ArrayList<>();
        List<Pengguna> daftarPengguna = new ArrayList<>();
        AsistenBaca asisten = new AsistenBaca();

        Admin admin = new Admin("ADM01", "Admin", "passwordAdmin");
        Pengguna dina = new Pengguna("USR01", "Dina", "passwordDina");
        Pengguna raka = new Pengguna("USR02", "Raka", "passwordRaka");
        daftarPengguna.add(dina);
        daftarPengguna.add(raka);

        System.out.println("=== PERSONAL READING ASSISTANT ===");

        judul("KF07", "Login Admin");
        System.out.println("  Login dengan password salah : " + admin.login("ADM01", "salah"));
        System.out.println("  Login dengan password benar : " + admin.login("ADM01", "passwordAdmin"));
        // POLYMORPHISM: variabel bertipe Akun berisi objek Admin, jadi yang muncul menu Admin.
        Akun akun = admin;
        akun.tampilkanMenu();

        judul("KF01", "Kelola Data Buku");
        admin.tambahBuku(katalog, new Buku("B01", "Laskar Pelangi", "Andrea Hirata", "Fiksi", 529));
        admin.tambahBuku(katalog, new Buku("B02", "Filosofi Teras", "Henry Manampiring", "Pengembangan Diri", 346));
        admin.tambahBuku(katalog, new Buku("B03", "Atomic Habits", "James Clear", "Pengembangan Diri", 352));
        admin.tambahBuku(katalog, new Buku("B04", "Clean Code", "Robert C. Martin", "Teknologi", 464));
        admin.tambahBuku(katalog, new Buku("B05", "Bumi Manusia", "Pramoedya Ananta Toer", "Fiksi", 535));
        Buku salahInput = new Buku("B06", "Buku Uji Coba", "Tanpa Nama", "Lainnya", 10);
        admin.tambahBuku(katalog, salahInput);
        tampilkanKatalog(katalog);
        admin.ubahBuku(katalog.get(3), "Clean Code", "Robert C. Martin", "Teknologi", 0);
        System.out.println("  Ubah B04 dengan halaman 0 ditolak, data tetap:");
        System.out.println("    " + katalog.get(3).info());
        System.out.println("  Hapus B06 (salah input) : " + admin.hapusBuku(katalog, salahInput));
        tampilkanKatalog(katalog);

        judul("KF02", "Kelola Data Pengguna");
        admin.ubahPengguna(raka, "Raka Pratama");
        for (Pengguna p : admin.lihatPengguna(daftarPengguna)) {
            System.out.println("  " + p.getIdAkun() + " - " + p.getNama());
        }

        judul("KF05", "Sesuaikan Rekomendasi");
        admin.sesuaikanRekomendasi(asisten, 0.7);
        System.out.println("  Bobot pola interaksi diubah menjadi 0.7");
        admin.logout();

        judul("KF07", "Login Pengguna");
        System.out.println("  Minta rekomendasi sebelum login:");
        dina.mintaRekomendasi(asisten, katalog);
        System.out.println("  Login Dina : " + dina.login("USR01", "passwordDina"));
        // POLYMORPHISM: perintah yang sama, tapi sekarang berisi Pengguna, jadi yang muncul menu Pengguna.
        akun = dina;
        akun.tampilkanMenu();

        judul("KF06", "Kelola Daftar Bacaan");
        dina.aturPreferensi("Fiksi");
        dina.aturTarget(40);
        dina.aturJadwal(LocalTime.of(20, 0));
        dina.tambahBacaan(katalog.get(0));
        dina.tambahBacaan(katalog.get(1));
        dina.tambahBacaan(katalog.get(3));
        dina.hapusBacaan(katalog.get(3));
        System.out.println("  Preferensi genre : " + dina.getPreferensiGenre());
        System.out.println("  Daftar bacaan    : " + dina.getDaftarBacaan().size() + " buku (Clean Code sudah dihapus)");

        judul("KF03", "Catat Aktivitas Membaca");
        Bacaan laskar = dina.getDaftarBacaan().get(0);
        Bacaan filosofi = dina.getDaftarBacaan().get(1);
        dina.catatAktivitas(laskar, new AktivitasBaca(LocalDate.of(2026, 12, 21), 0, 45, 30));
        dina.catatAktivitas(laskar, new AktivitasBaca(LocalDate.of(2026, 12, 22), 45, 110, 50));
        dina.catatAktivitas(filosofi, new AktivitasBaca(LocalDate.of(2026, 12, 23), 0, 30, 25));
        System.out.println("  3 sesi membaca tersimpan");
        try {
            new AktivitasBaca(LocalDate.of(2026, 12, 24), 110, 90, 20);
        } catch (IllegalArgumentException e) {
            System.out.println("  Sesi halaman 110 ke 90 ditolak: " + e.getMessage());
        }

        judul("KF04", "Lihat Statistik Membaca");
        System.out.print(dina.lihatProgres());
        System.out.println(dina.lihatStatistik());

        judul("KF08", "Minta Rekomendasi Buku");
        IRekomendasi layanan = asisten;
        List<Buku> hasil = dina.mintaRekomendasi(layanan, katalog);
        for (int i = 0; i < hasil.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + hasil.get(i).info());
        }
        dina.logout();

        judul("KF02", "Pantau Aktivitas Pengguna (Admin)");
        admin.login("ADM01", "passwordAdmin");
        System.out.print(admin.pantauAktivitas(daftarPengguna));
        admin.logout();

        System.out.println();
        System.out.println("=== Program selesai ===");
    }

    private static void judul(String kode, String nama) {
        System.out.println();
        System.out.println("[" + kode + "] " + nama);
    }

    private static void tampilkanKatalog(List<Buku> katalog) {
        System.out.println("  Katalog (" + katalog.size() + " buku):");
        for (Buku b : katalog) {
            System.out.println("    " + b.info());
        }
    }
}
