public class Buku {
    private String idBuku;
    private String judul;
    private String penulis;
    private String genre;
    private int jumlahHalaman;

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

    public String info() {
        return String.format("[%s] %s, %s (%s, %d hlm)", idBuku, judul, penulis, genre, jumlahHalaman);
    }
}
