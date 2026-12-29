import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

// Class Akun: data dasar yang dimiliki semua akun (id, nama, password, status login).
// ABSTRACTION: Akun adalah abstract class, tidak bisa dibuat objeknya langsung.
// Akun menjadi class induk untuk Admin dan Pengguna (INHERITANCE).
public abstract class Akun {
    // ENCAPSULATION: data akun dibuat private.
    private String idAkun;
    private String nama;
    private String passwordHash;
    private boolean loginAktif;

    // Constructor: menyimpan data akun, password langsung diubah jadi hash.
    public Akun(String id, String nama, String password) {
        this.idAkun = id;
        this.nama = nama;
        this.passwordHash = buatHash(password);
        this.loginAktif = false;
    }

    public String getIdAkun() {
        return idAkun;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.isBlank()) {
            this.nama = nama;
        }
    }

    // KF07: mencocokkan id dan password. Hasilnya true kalau benar, false kalau salah.
    // Method login ditulis sekali di sini, lalu diwarisi Admin dan Pengguna.
    public boolean login(String id, String password) {
        loginAktif = idAkun.equals(id) && passwordHash.equals(buatHash(password));
        return loginAktif;
    }

    public boolean isLoginAktif() {
        return loginAktif;
    }

    // Mengeluarkan akun dari sistem.
    public void logout() {
        loginAktif = false;
    }

    // ABSTRACTION: method abstract tanpa isi.
    // Admin dan Pengguna wajib mengisinya sendiri (dasar POLYMORPHISM).
    public abstract void tampilkanMenu();

    // ENCAPSULATION: method private, hanya dipakai di dalam class Akun.
    // kata sandi tidak disimpan apa adanya, tetapi dalam bentuk hash SHA-256
    private static String buatHash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hasil = md.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hasil) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 tidak tersedia", e);
        }
    }
}
