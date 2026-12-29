import java.util.ArrayList;
import java.util.List;

// Class Admin: akun pengelola sistem (kelola buku, kelola pengguna, atur rekomendasi).
// INHERITANCE: Admin mewarisi atribut dan method dari Akun lewat kata "extends".
public class Admin extends Akun {

    public Admin(String id, String nama, String password) {
        super(id, nama, password);
    }

    // POLYMORPHISM (overriding): Admin menulis ulang tampilkanMenu() dengan menu khusus Admin.
    @Override
    public void tampilkanMenu() {
        System.out.println("Menu Admin (" + getNama() + "):");
        System.out.println("  1. Kelola data buku");
        System.out.println("  2. Kelola data pengguna");
        System.out.println("  3. Pantau aktivitas pengguna");
        System.out.println("  4. Sesuaikan rekomendasi");
        System.out.println("  5. Logout");
    }

    // KF01: menambah buku ke katalog, buku yang sama tidak ditambah dua kali.
    public void tambahBuku(List<Buku> katalog, Buku buku) {
        if (buku != null && !katalog.contains(buku)) {
            katalog.add(buku);
        }
    }

    // KF01: mengubah data buku lewat ubahInfo() milik Buku.
    public void ubahBuku(Buku buku, String judul, String penulis, String genre, int halaman) {
        buku.ubahInfo(judul, penulis, genre, halaman);
    }

    // KF01: menghapus buku dari katalog.
    public boolean hapusBuku(List<Buku> katalog, Buku buku) {
        return katalog.remove(buku);
    }

    // KF02: menampilkan daftar pengguna.
    public List<Pengguna> lihatPengguna(List<Pengguna> daftar) {
        return new ArrayList<>(daftar);
    }

    // KF02: mengubah nama pengguna.
    public void ubahPengguna(Pengguna pengguna, String nama) {
        pengguna.setNama(nama);
    }

    // KF02: meringkas aktivitas setiap pengguna (jumlah buku, sesi, dan halaman).
    public String pantauAktivitas(List<Pengguna> daftar) {
        StringBuilder sb = new StringBuilder();
        for (Pengguna p : daftar) {
            int sesi = 0;
            int halaman = 0;
            for (Bacaan b : p.getDaftarBacaan()) {
                for (AktivitasBaca a : b.getRiwayat()) {
                    sesi++;
                    halaman += a.hitungHalaman();
                }
            }
            sb.append(String.format("  %-6s %-13s | %d buku di daftar | %d sesi | %d halaman%n",
                    p.getIdAkun(), p.getNama(), p.getDaftarBacaan().size(), sesi, halaman));
        }
        return sb.toString();
    }

    // KF05: Admin mengatur bobot rekomendasi milik AsistenBaca.
    public void sesuaikanRekomendasi(AsistenBaca asisten, double bobot) {
        asisten.setBobotInteraksi(bobot);
    }
}
