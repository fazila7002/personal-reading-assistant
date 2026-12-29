// Class Buku: menyimpan data satu buku di katalog (id, judul, penulis, genre, jumlah halaman).
// ENCAPSULATION: semua atribut dibuat private, jadi tidak bisa diubah langsung dari class lain.
public class Buku {
    private String idBuku;
    private String judul;
    private String penulis;
    private String genre;
    private int jumlahHalaman;

    // Constructor: dipakai saat Admin menambah buku baru.
    public Buku(String id, String judul, String penulis, String genre, int halaman) {
        this.idBuku = id;
        this.judul = judul;
        this.penulis = penulis;
        this.genre = genre;
        this.jumlahHalaman = halaman;
    }

    public String getIdBuku() {
        return idBuku;
    }

    public String getGenre() {
        return genre;
    }

    public int getJumlahHalaman() {
        return jumlahHalaman;
    }

    // ENCAPSULATION: satu-satunya cara mengubah data buku.
    // Data kosong atau jumlah halaman 0 ditolak, jadi data tetap valid.
    public void ubahInfo(String judul, String penulis, String genre, int halaman) {
        if (judul != null && !judul.isBlank()
                && penulis != null && !penulis.isBlank()
                && genre != null && !genre.isBlank()
                && halaman > 0) {
            this.judul = judul;
            this.penulis = penulis;
            this.genre = genre;
            this.jumlahHalaman = halaman;
        }
    }

    // Mengembalikan data buku dalam satu baris teks untuk ditampilkan di terminal.
    public String info() {
        return String.format("[%s] %s, %s (%s, %d hlm)", idBuku, judul, penulis, genre, jumlahHalaman);
    }
}
