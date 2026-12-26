# Personal Reading Assistant

Program Java berbasis console untuk tugas kelompok Perancangan Berorientasi Objek (PBO-TI306) kelas A, Universitas Muhammadiyah Yogyakarta.

Program ini bukan aplikasi lengkap. Isinya adalah implementasi 8 class dari rancangan Bab III laporan, lalu `Main.java` menjalankan skenario setiap use case (KF01 sampai KF08) dan menampilkan hasilnya di terminal. Data disimpan di memori (List), tanpa database.

## Anggota kelompok

| Nama | NIM | Bagian kode |
|---|---|---|
| Citra Zahra Dwidiarizqi | 20250140059 | Akun, Admin, AktivitasBaca |
| Sabrina Kayla Syifa | 20250140132 | Pengguna, AsistenBaca, IRekomendasi |
| Aswarina Zalfa Bovalni | 20250140150 | Bacaan, Main |
| Fazilatun Nisa Muslimah | 20250140119 | Diagram UML (Bab V), repository |
| Nazypa Aisy Putri | 20250140138 | Buku |

## Laporan

Laporan lengkap ada di folder `laporan/` dalam format PDF.

## Struktur folder

```
src/
  Akun.java           abstract class induk Admin dan Pengguna
  Admin.java          KF01, KF02, KF05
  Pengguna.java       KF03, KF04, KF06, KF08
  Buku.java           data buku
  Bacaan.java         satu buku di daftar bacaan pengguna
  AktivitasBaca.java  satu sesi membaca
  IRekomendasi.java   interface rekomendasi
  AsistenBaca.java    implementasi rekomendasi
  Main.java           skenario uji coba semua use case
diagram/              class diagram dan use case diagram (Bab V)
laporan/              laporan tugas kelompok (PDF)
```

## Cara menjalankan

Butuh JDK 11 atau lebih baru. Cek dengan `java -version`.

```
javac -d out src/*.java
java -cp out Main
```

Di Command Prompt Windows, kalau `src/*.java` tidak terbaca, pakai `javac -d out src\*.java`.
