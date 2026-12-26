import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public abstract class Akun {
    private String idAkun;
    private String nama;
    private String passwordHash;
    private boolean loginAktif;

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

    public boolean login(String id, String password) {
        loginAktif = idAkun.equals(id) && passwordHash.equals(buatHash(password));
        return loginAktif;
    }

    public boolean isLoginAktif() {
        return loginAktif;
    }

    public void logout() {
        loginAktif = false;
    }

    public abstract void tampilkanMenu();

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
