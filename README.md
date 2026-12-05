# PustakaDigital Desktop

[![Video demonstrasi PustakaDigital Desktop](https://img.youtube.com/vi/EZd1i1w2TeE/maxresdefault.jpg)](https://youtu.be/EZd1i1w2TeE)

Anggota Kelompok 5, diurutkan berdasarkan abjad:

- Abdullah Affandi
- Farel Gilang Satrio
- Irfan Kurniawan
- Najwa Khairunnisa

PustakaDigital Desktop adalah aplikasi desktop untuk membaca dan mengelola koleksi
buku elektronik berformat PDF. Antarmukanya dibangun dengan JavaFX, FXML, dan CSS.
Datanya disimpan di MySQL/MariaDB `optl_pustaka`, database yang sama dengan proyek
web PHP pendamping, jadi akun, katalog, dan progres baca di desktop berasal dari
data yang sama dengan web. Berkas PDF dan sampul disimpan terpisah di folder
`storage/` milik proyek desktop.

Ada dua peran pengguna:

| Peran | Yang bisa dilakukan |
|---|---|
| Admin (pengelola perpustakaan) | Mengelola koleksi buku, penulis, kategori, dan akun pengguna, serta melihat ringkasan statistik perpustakaan. |
| Anggota (pembaca) | Mencari dan membaca buku, menyimpan buku ke rak baca pribadi, memperbarui status baca, dan melanjutkan bacaan dari halaman terakhir. |

Aplikasi langsung membuka halaman **Masuk**. Tidak ada beranda publik.

## Daftar Isi

- [Fitur dan Prosedur Penggunaan](#fitur-dan-prosedur-penggunaan)
- [Teknologi yang Digunakan](#teknologi-yang-digunakan)
- [Prasyarat](#prasyarat)
- [Instalasi dan Menjalankan Aplikasi](#instalasi-dan-menjalankan-aplikasi)
- [Build dan Test](#build-dan-test)
- [Konfigurasi](#konfigurasi)
- [Akun Demo](#akun-demo)
- [Struktur Proyek](#struktur-proyek)
- [Dokumentasi, Video, dan Class Diagram](#dokumentasi-video-dan-class-diagram)
- [Catatan Penting](#catatan-penting)
- [Troubleshooting](#troubleshooting)
- [Pengembangan](#pengembangan)

## Fitur dan Prosedur Penggunaan

Prosedur di bawah ini merangkum
[Daftar Fitur dan Prosedur Aplikasi](public/Daftar_Fitur_dan_Prosedur_Aplikasi.pdf);
perilakunya mengikuti aplikasi saat ini. Kolom wajib ditandai bintang merah (`*`),
dan tombol simpan baru aktif setelah kolom itu terisi.

### Bagian Awalan Aplikasi

#### Fitur Login

1. Masukkan email dan password di halaman login.
2. Klik **Masuk**. Tombol ini aktif setelah kedua kolom terisi.
3. Akun yang dinonaktifkan admin tidak bisa masuk.

#### Fitur Registrasi (Daftar Akun Baru)

1. Kalau belum punya akun, klik **Daftar Sekarang**.
2. Isi email, nama lengkap, password, dan konfirmasi password.
3. Klik **Daftar Sekarang** untuk menyelesaikan pendaftaran.

### Bagian Pengguna (Anggota)

Dashboard menampilkan jumlah buku yang tersedia, buku yang tersimpan di rak, dan
buku yang sedang atau sudah selesai dibaca. Dari sini kamu juga bisa melanjutkan
bacaan atau melihat buku yang baru ditambahkan.

#### Fitur Katalog Buku

1. Dari dashboard, klik **Katalog Buku** di navigasi kiri.
2. Cari buku berdasarkan judul, penulis, atau ISBN, lalu saring berdasarkan
   kategori atau urutkan hasilnya.
3. Klik buku untuk membuka detailnya: sinopsis, penulis, kategori, penerbit,
   tahun, jumlah halaman, dan ISBN.
4. Di halaman detail, ubah status buku lewat dropdown rak atau klik
   **Baca Sekarang**. Kalau statusnya sudah *Telah dibaca*, tombolnya berubah
   menjadi **Baca Ulang**.

#### Fitur Baca PDF dan Progres Baca

1. Klik **Baca Sekarang** atau **Lanjutkan** untuk membuka pembaca PDF.
2. Gunakan tombol **Sebelumnya** dan **Berikutnya** untuk pindah halaman.
   Persentase dan status baca tampil di bagian atas, dekat judul buku.
3. Halaman terakhir yang kamu baca tersimpan otomatis, jadi bacaan bisa
   dilanjutkan nanti. Pembaca ini tidak punya zoom, bookmark, atau daftar bab.

#### Fitur Rak Saya

1. Dari dashboard, klik **Rak Saya** di navigasi kiri.
2. Cari atau saring buku di rak. Setiap baris menampilkan nama buku, kategori,
   dan progres (`halaman saat ini / total halaman`).
3. Dari sini kamu bisa melanjutkan bacaan, mengubah status, atau menghapus buku
   dari rak setelah konfirmasi. Ada empat status: *Akan dibaca*, *Sedang dibaca*,
   *Telah dibaca*, dan *Tidak Tertarik*.

#### Fitur Edit Profil (Profil Saya)

1. Di dashboard, klik avatar profil di kanan header.
2. Dialog Profil Saya terbuka. Di sini kamu bisa mengubah nama lengkap, email,
   dan password. Untuk mengganti password, isi password lama, password baru,
   dan konfirmasinya; setiap kolom password punya ikon mata untuk melihat isinya.
3. Klik **Simpan** atau **Batal**. Role tidak bisa diubah dari halaman ini.

### Bagian Admin

Dashboard admin menampilkan jumlah buku, anggota, kategori, dan penulis, ditambah
rangkuman buku terbaru, genre terbanyak, penulis terbanyak, dan penerbit
terbanyak. Ada juga pintasan untuk menambah buku dan pengguna.

#### Fitur Kelola Koleksi

1. Dari dashboard, klik **Kelola Koleksi** di navigasi kiri.
2. Halamannya punya tiga tab: **Buku**, **Penulis**, dan **Kategori**.
3. Di tiap tab kamu bisa mencari dan menyaring data.

#### Fitur Kelola Koleksi: Buku

1. Buka tab **Buku**.
2. Di sini kamu bisa menambah atau mengedit buku. Isi judul, penerbit, penulis,
   genre (kategori), dan berkas PDF. Penulis, genre, atau penerbit yang belum ada
   akan dibuat otomatis saat kamu menyimpan.
3. Klik **Nonaktifkan** untuk menyembunyikan buku dari katalog. Datanya tidak
   dihapus dan bisa diaktifkan lagi nanti.

#### Fitur Kelola Koleksi: Penulis

1. Buka tab **Penulis**.
2. Tambahkan atau edit penulis di sini. Kolomnya nama lengkap, negara, dan bio.
3. Klik ikon sampah untuk menghapus penulis, lalu konfirmasi. Penulis yang masih
   terhubung dengan buku tidak bisa dihapus.

#### Fitur Kelola Koleksi: Kategori

1. Buka tab **Kategori**.
2. Tambahkan atau edit kategori di sini, lengkap dengan nama dan deskripsinya.
3. Klik ikon sampah untuk menghapus kategori, lalu konfirmasi. Kategori yang
   masih dipakai buku tidak bisa dihapus.

#### Fitur Kelola Pengguna

1. Dari dashboard, klik **Kelola Pengguna** di navigasi kiri.
2. Cari pengguna berdasarkan nama atau email.
3. Untuk menambah pengguna, isi email, nama lengkap, role, dan password.
4. Untuk mereset password, klik ikon pensil pada akun, lalu klik
   **Reset Password**. Aplikasi menampilkan password sementara acak satu kali
   kepada admin; simpan akun setelahnya.
5. Klik **Nonaktifkan** untuk mematikan akses akun tanpa menghapus datanya.

## Teknologi yang Digunakan

| Teknologi | Versi / Keterangan |
|---|---|
| Java (JDK) | 21 |
| JavaFX (controls, fxml, swing) | 21.0.13 |
| Tampilan | FXML + CSS |
| Database | MySQL/MariaDB, database `optl_pustaka`, via MySQL Connector/J 8.4.0 |
| Pembaca PDF | Apache PDFBox 3.0.5 |
| Hash password | BCrypt 0.10.2 (kompatibel hash `$2y$` dari proyek web PHP) |
| Build tool | Maven Wrapper 3.9.9 (tidak perlu Maven terinstal) |
| Pengujian | JUnit 5.11.4 |

Aplikasi memakai arsitektur berlapis. Controller tidak menulis SQL: query ada di
`repository/` (JDBC dengan prepared statement), sedangkan aturan bisnis ada di
`service/`. Penjelasan lengkapnya di [docs/architecture.md](docs/architecture.md)
dan [docs/PETA-KODE.md](docs/PETA-KODE.md).

## Prasyarat

Yang perlu disiapkan:

1. JDK 21 atau lebih baru. Cek dengan `java -version`.
2. MySQL atau MariaDB yang berjalan di `localhost:3306`, bisa instalasi langsung,
   XAMPP, atau Docker.
3. Git untuk meng-clone repositori.
4. Koneksi internet saat pertama kali menjalankan Maven, karena Maven mengunduh
   dependensi dan wrapper-nya.

## Instalasi dan Menjalankan Aplikasi

### Langkah 1: Clone repositori

```powershell
git clone https://github.com/0Zeroiszero/Desktop-perpustakaan-berbasis-web.git
cd Desktop-perpustakaan-berbasis-web
```

```bash
git clone https://github.com/0Zeroiszero/Desktop-perpustakaan-berbasis-web.git
cd Desktop-perpustakaan-berbasis-web
```

### Langkah 2: Siapkan database `optl_pustaka`

Dump database ada di [`database/optl_pustaka.sql`](database/optl_pustaka.sql).
File ini membuat database `optl_pustaka` kalau belum ada, lalu mengisi tabel dan
data contoh, termasuk akun demo di bawah. Cukup impor sekali. Hati-hati: dump
memakai `DROP TABLE IF EXISTS`, jadi tabel lama dengan nama yang sama akan
ditimpa.

Lewat terminal (CMD di Windows, atau bash di Linux/macOS):

```bash
mysql -u root -p < database/optl_pustaka.sql
```

Lewat PowerShell (Windows):

```powershell
Get-Content database\optl_pustaka.sql | mysql -u root -p
```

Lewat phpMyAdmin: buka tab Import, pilih file `database/optl_pustaka.sql`, lalu
klik Go.

### Langkah 3: Konfigurasi koneksi database

Pengaturan awal ada di `src/main/resources/config/database.properties`:

```properties
db.host=localhost
db.port=3306
db.name=optl_pustaka
db.user=root
db.password=
```

Sesuaikan `db.user` dan `db.password` dengan MySQL kamu. Nilai yang sama bisa
ditimpa per sesi terminal lewat environment variable `DB_HOST`, `DB_PORT`,
`DB_NAME`, `DB_USER`, dan `DB_PASSWORD` (lihat [Konfigurasi](#konfigurasi)).
Kalau MySQL memakai password, isi `db.password` atau set `DB_PASSWORD`, dan jangan
commit kredensial asli.

### Langkah 4: Jalankan aplikasi

Windows (PowerShell/CMD):

```powershell
.\mvnw.cmd javafx:run
```

Linux/macOS:

```bash
./mvnw javafx:run
```

Tunggu Maven selesai; aplikasi langsung membuka halaman **Masuk**. Kalau memakai
IntelliJ IDEA, buka proyek lalu jalankan kelas `com.perpustakaan.Launcher`, atau
jalankan goal Maven `javafx:run`.

### Langkah 5: Masuk atau daftar akun

Masuk dengan akun demo ([daftar di bawah](#akun-demo)), atau buat akun lewat
halaman **Daftar** dengan mengisi email, nama lengkap, password, dan konfirmasi
password. Setelah masuk, kamu akan melihat dashboard sesuai role akun.

## Build dan Test

```powershell
.\mvnw.cmd test
.\mvnw.cmd -DskipTests package
```

```bash
./mvnw test
./mvnw -DskipTests package
```

Build menghasilkan JAR shaded yang sudah membawa dependensinya:
`target/perpustakaan-desktop-1.0.0.jar`. Jalankan dengan:

```bash
java -jar target/perpustakaan-desktop-1.0.0.jar
```

Detail pengujian ada di [docs/testing.md](docs/testing.md). `UiScreenshotTest`
adalah alat bantu visual yang dijalankan manual dari IDE dan tidak ikut surefire.

## Konfigurasi

### Koneksi database

File `src/main/resources/config/database.properties` (lihat
[Langkah 3](#langkah-3-konfigurasi-koneksi-database)) juga bisa ditimpa lewat
environment variable per sesi:

Windows (PowerShell):

```powershell
$env:DB_HOST = "localhost"
$env:DB_PORT = "3306"
$env:DB_NAME = "optl_pustaka"
$env:DB_USER = "root"
$env:DB_PASSWORD = "password_mysql_kamu"
.\mvnw.cmd javafx:run
```

Linux/macOS:

```bash
export DB_HOST=localhost DB_PORT=3306 DB_NAME=optl_pustaka DB_USER=root
export DB_PASSWORD=password_mysql_kamu
./mvnw javafx:run
```

### Berkas PDF dan cover

PDF dan cover disimpan di folder proyek desktop, bukan di folder proyek web:

```text
storage/ebook/{id_buku}.pdf
storage/cover/{id_buku}.jpg
```

Database menyimpan path relatif berformat web, misalnya `storage/ebooks/1.pdf`
dan `uploads/covers/1.jpg`. Kelas `AppPaths` menerjemahkan path itu ke file lokal
di `storage/`. Database-nya sama, tetapi berkasnya tidak: PDF atau cover yang
diunggah lewat web tidak otomatis muncul di desktop, begitu juga sebaliknya.
Batas unggah saat ini 5 MB untuk cover dan 50 MB untuk ebook (diatur di
`src/main/resources/config/app.properties`). Buku tanpa cover akan dibuatkan
cover otomatis 600×800.

Detail skema database ada di [docs/database.md](docs/database.md).

## Akun Demo

Akun berikut sudah ada di dalam dump `optl_pustaka.sql` dan sama dengan proyek web:

| Peran | Email | Password |
|---|---|---|
| Admin | `admin@pustaka.com` | `admin123` |
| Anggota | `andi@email.com` | `andi123` |

Akun baru bisa dibuat sendiri lewat halaman pendaftaran, atau oleh admin lewat
menu **Kelola Pengguna**.

## Struktur Proyek

```text
.
├── database/
│   └── optl_pustaka.sql          Dump database (skema + data contoh/akun demo)
├── docs/                         Dokumentasi teknis aplikasi (lihat tabel di bawah)
│   └── site/                     Situs dokumentasi (React + Vite + MUI)
├── public/                       Aset publik untuk README ini (video, diagram, PDF)
├── src/
│   ├── main/java/com/perpustakaan/
│   │   ├── Main.java, Launcher.java   Titik masuk aplikasi
│   │   ├── config/             Konfigurasi & koneksi database, lokasi file
│   │   ├── controller/         auth, shell, admin, member, catalog, reader
│   │   ├── exception/          Error aplikasi dan validasi
│   │   ├── model/              Data antar lapisan (Ebook, User, ReadingStatus, ...)
│   │   ├── repository/         Satu-satunya tempat query SQL/JDBC
│   │   ├── security/           Sesi login, hash BCrypt, kontrol akses
│   │   ├── service/            Aturan bisnis dan validasi
│   │   ├── util/               Fungsi bantu (async, format, slug, paginasi teks)
│   │   └── view/               Navigasi, dialog, dan komponen UI
│   ├── main/resources/
│   │   ├── config/             database.properties, app.properties
│   │   ├── css/                theme.css, components.css, catalog.css, reader.css, ...
│   │   └── fxml/               Deklarasi tampilan per halaman
│   └── test/java/              Smoke test integrasi dan GUI
├── storage/
│   ├── ebook/{id}.pdf          Berkas buku milik proyek desktop
│   └── cover/{id}.jpg          Sampul buku
├── pom.xml                       Definisi build Maven (JavaFX, MySQL, PDFBox, ...)
├── mvnw / mvnw.cmd               Maven Wrapper (Windows: mvnw.cmd)
└── README.md                     File ini
```

## Dokumentasi, Video, dan Class Diagram

Aset dokumentasi ada di folder `public/` pada root repositori dan bisa dibuka
langsung dari README ini.

| Aset | Lokasi publik | Isi |
|---|---|---|
| Video demonstrasi aplikasi | [public/Project-UAS.mp4](public/Project-UAS.mp4) | Video demonstrasi penggunaan fitur aplikasi. |
| Class diagram | [public/class-diagram-kelompok-5.png](public/class-diagram-kelompok-5.png) | Diagram kelas Kelompok 5. |
| Daftar fitur dan prosedur | [public/Daftar_Fitur_dan_Prosedur_Aplikasi.pdf](public/Daftar_Fitur_dan_Prosedur_Aplikasi.pdf) | Prosedur penggunaan lengkap; ringkasannya ada di bagian [Fitur](#fitur-dan-prosedur-penggunaan). |

![Class Diagram Kelompok 5](public/class-diagram-kelompok-5.png)

Dokumentasi teknis di folder [`docs/`](docs/):

| Dokumen | Isi |
|---|---|
| [docs/ALUR-APLIKASI.md](docs/ALUR-APLIKASI.md) | Alur aplikasi dari `Main.java` sampai reader; mulai membaca kode dari sini. |
| [docs/PETA-KODE.md](docs/PETA-KODE.md) | Fungsi tiap folder/package dan di mana kode seharusnya berada. |
| [docs/architecture.md](docs/architecture.md) | Arsitektur berlapis dan keputusan teknis. |
| [docs/database.md](docs/database.md) | Skema `optl_pustaka`, tabel/view, status baca, dan lokasi berkas. |
| [docs/user-guide.md](docs/user-guide.md) | Panduan pengguna terperinci, termasuk perilaku rak baca dan progres. |
| [docs/testing.md](docs/testing.md) | Cara menjalankan dan isi pengujian. |
| [docs/site/](docs/site/) | Situs dokumentasi berbasis React/Vite/MUI: jalankan `npm install` lalu `npm run dev` di folder tersebut. |

## Catatan Penting

- Format buku hanya PDF. Tidak ada pilihan EPUB atau MOBI di UI maupun database.
- Login memakai email, bukan username. Hash password BCrypt-nya kompatibel dengan
  proyek web PHP (`$2y$`), jadi akun dari web bisa dipakai di desktop dan sebaliknya.
- Satu buku punya satu penulis. Penulis, penerbit, atau genre dengan nama yang
  sama memakai satu baris data, bukan duplikat; slug-nya dibuat unik otomatis.
- Buku dan akun pengguna tidak dihapus, hanya dinonaktifkan lewat kolom
  `is_active`. Yang bisa dihapus permanen hanya item rak baca milik pengguna.
- Empat status rak di database memakai nilai Inggris (`to_read`, `reading`,
  `finished`, `not_interested`) dengan label Indonesia *Akan dibaca*,
  *Sedang dibaca*, *Telah dibaca*, dan *Tidak Tertarik*. Persentase baca dihitung
  dari halaman terakhir yang dibaca; memilih status *Telah dibaca* memaksa progres
  ke 100% (halaman terakhir).
- Kolom wajib ditandai bintang merah, dan tombol simpan baru aktif setelah kolom
  itu terisi.

## Troubleshooting

| Masalah | Penyebab umum | Solusi |
|---|---|---|
| `JAVA_HOME is not defined correctly` / Maven Wrapper gagal jalan | `JAVA_HOME` kosong, menunjuk folder yang salah, atau JDK belum terinstal | Instal JDK 21, arahkan `JAVA_HOME` ke folder JDK tersebut (Windows PowerShell sesi ini: `$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"`), lalu verifikasi `java -version` dan `.\mvnw.cmd -version` / `./mvnw -version`. |
| Koneksi database gagal (`Communications link failure`, *Connection refused*) | MySQL/MariaDB belum berjalan, port salah, atau kredensial di konfigurasi tidak cocok | Jalankan server MySQL (service/XAMPP/Docker), cek `db.port` (default `3306`) dan `db.user`/`db.password` di `database.properties` atau env `DB_*`. |
| Tabel/database `optl_pustaka` tidak ditemukan | Dump database belum diimpor | Ikuti [Langkah 2](#langkah-2-siapkan-database-optl_pustaka) untuk mengimpor `database/optl_pustaka.sql`. |
| Login ditolak padahal data baru diimpor | Salah email/password, atau akun sedang dinonaktifkan admin | Gunakan akun demo persis seperti tabel [Akun Demo](#akun-demo); akun nonaktif memang tidak bisa masuk, jadi minta admin mengaktifkannya kembali. |
| Buku muncul di katalog tetapi PDF tidak terbuka | Berkas PDF tidak ada di `storage/ebook/` atau nama file/path di database tidak cocok | Pastikan berkas tersimpan sebagai `storage/ebook/{book_id}.pdf` di proyek desktop ini (lihat `AppPaths`); unggah ulang berkasnya lewat Kelola Koleksi bila perlu. |
| Tombol simpan tidak aktif | Masih ada kolom wajib (`*`) yang kosong | Isi semua kolom berbintang merah terlebih dahulu. |
| `git status` menunjukkan ratusan file berubah padahal isinya sama | Perbedaan CRLF (Windows/WSL) vs LF di repositori | Repositori kini memakai `.gitattributes` (`* text=auto eol=lf`, biner ditandai `binary`) sehingga perbedaan akhir baris tidak lagi terhitung sebagai perubahan. |
| `git fetch` gagal: `bad object refs/...:Zone.Identifier` | File metadata Windows `*:Zone.Identifier` ikut tersalin ke dalam folder `.git/` | Hapus file `*:Zone.Identifier` di dalam `.git/` (terutama di `refs/heads` dan `refs/remotes`); file tersebut bukan berkas asli dan sudah diabaikan `.gitignore` (`*:Zone.Identifier`). |
| Port `3306` sudah dipakai aplikasi lain | MySQL/MariaDB lain atau XAMPP lain sedang berjalan | Hentikan server yang bentrok, atau sesuaikan `DB_PORT` dan `db.port`. |

## Pengembangan

Aturan utama kode: controller tidak menulis SQL. Query hanya ada di `repository/`,
aturan bisnis hanya di `service/`. Untuk menambah halaman baru:

1. Buat FXML di `src/main/resources/fxml/<grup>/`.
2. Buat controller di `controller/<grup>/` dengan `fx:controller` yang sesuai.
3. Daftarkan rute di `view/Route.java`.
4. Tambah navigasi di `MainShellController` bila perlu.
5. Tambah FXML ke `UiSmokeTest` supaya tetap teruji.

Panduan lengkapnya ada di [docs/architecture.md](docs/architecture.md) dan
[docs/PETA-KODE.md](docs/PETA-KODE.md).
