# Penjelasan Detail Source Code — Sistem Manajemen Pegawai Toko

Dokumen ini menjelaskan secara rinci **setiap baris** dan **setiap fungsi (method)** pada keempat file source code Java yang dibuat untuk memenuhi studi kasus UTS Pemrograman Berorientasi Objek (IF504).

---

## Ringkasan Arsitektur PBO

Proyek ini menerapkan 4 pilar utama Pemrograman Berorientasi Objek:

1. **Encapsulation (Enkapsulasi):** Seluruh atribut pada `Pegawai`, `PegawaiTetap`, dan `PegawaiHarian` menggunakan access modifier `private` dan diakses/diubah melalui `getter` dan `setter` dengan validasi data.
2. **Abstraction (Abstraksi):** `Pegawai` dideklarasikan sebagai `abstract class` dengan abstract method `hitungGaji()` dan `getJenisPegawai()`, sehingga setiap subclass wajib menentukan cara perhitungan gajinya masing-masing.
3. **Inheritance (Pewarisan):** `PegawaiTetap` dan `PegawaiHarian` mewarisi seluruh atribut dan perilaku umum dari `Pegawai` menggunakan keyword `extends` dan `super(...)`.
4. **Polymorphism (Polimorfisme):** Pada `Main.java`, array bertipe `Pegawai[]` menampung objek `PegawaiTetap` dan `PegawaiHarian`. Pemanggilan `pegawai.tampilkanInfo()` dan `pegawai.hitungGaji()` secara dinamis mengeksekusi implementasi sesuai tipe objek aslinya (*runtime polymorphism / dynamic binding*).

---

## 1. File `src/Pegawai.java` (Abstract Superclass)

### Penjelasan Per Baris

| Baris | Kode | Penjelasan |
| --- | --- | --- |
| 1 | `import java.text.NumberFormat;` | Mengimpor class `NumberFormat` dari pustaka standar Java untuk memformat angka menjadi format mata uang. |
| 2 | `import java.util.Locale;` | Mengimpor class `Locale` untuk menentukan standar lokal bahasa dan negara (Indonesia / `id-ID`). |
| 4–7 | `/** ... */` | Komentar Javadoc yang mendokumentasikan tujuan class `Pegawai`. |
| 8 | `public abstract class Pegawai {` | Mendeklarasikan class `Pegawai` bersifat `public` (dapat diakses dari mana saja) dan `abstract` (tidak bisa diinstansiasi langsung dengan `new Pegawai(...)`, hanya bisa diwarisi). |
| 10 | `private String nama;` | Atribut untuk menyimpan nama lengkap pegawai. Bersifat `private` agar terlindungi (enkapsulasi). |
| 11 | `private String idPegawai;` | Atribut untuk menyimpan ID unik pegawai (misal `PT-001`, `PH-001`). Bersifat `private`. |
| 12 | `private String posisi;` | Atribut untuk menyimpan jabatan/posisi pegawai di toko (misal `Kepala Toko`, `Pramuniaga`). Bersifat `private`. |
| 21–25 | `public Pegawai(String nama, String idPegawai, String posisi) { ... }` | **Constructor** superclass. Keyword `this` membedakan atribut milik objek (`this.nama`) dari parameter constructor (`nama`). |
| 28–30 | `public String getNama() { return nama; }` | **Getter** untuk membaca nilai atribut `nama`. |
| 32–37 | `public void setNama(String nama) { ... }` | **Setter** untuk mengubah nilai `nama`. Baris 33–35 memvalidasi agar `nama` tidak `null` dan tidak berupa spasi kosong (`trim().isEmpty()`), lalu melempar `IllegalArgumentException` jika tidak valid. |
| 40–42 | `public String getIdPegawai() { return idPegawai; }` | **Getter** untuk membaca nilai atribut `idPegawai`. |
| 44–49 | `public void setIdPegawai(String idPegawai) { ... }` | **Setter** untuk mengubah `idPegawai` dengan validasi tidak boleh `null` atau kosong. |
| 52–54 | `public String getPosisi() { return posisi; }` | **Getter** untuk membaca nilai atribut `posisi`. |
| 56–61 | `public void setPosisi(String posisi) { ... }` | **Setter** untuk mengubah `posisi` dengan validasi tidak boleh `null` atau kosong. |
| 69 | `public abstract double hitungGaji();` | **Abstract method** tanpa body `{}`. Memaksa setiap subclass (`PegawaiTetap`, `PegawaiHarian`) mengimplementasikan rumus perhitungan gajinya sendiri dan mengembalikan nilai bertipe `double`. |
| 77 | `public abstract String getJenisPegawai();` | **Abstract method** untuk mengembalikan label kategori pegawai (`"Pegawai Tetap"` atau `"Pegawai Harian"`). |
| 86–89 | `protected String formatRupiah(double nominal) { ... }` | **Helper method** dengan modifier `protected` (dapat diakses oleh `Pegawai` dan seluruh subclass-nya). Baris 87 membuat formatter mata uang lokal Indonesia (`Locale.forLanguageTag("id-ID")`), lalu baris 88 mengembalikan string hasil format (contoh: `Rp5.500.000,00`). |
| 95–101 | `public void tampilkanInfo() { ... }` | Menampilkan informasi dasar pegawai ke konsol: `idPegawai`, `nama`, `posisi`, hasil pemanggilan polimorfik `getJenisPegawai()`, dan `formatRupiah(hitungGaji())`. |

### Ringkasan Fungsi/Method di `Pegawai.java`
- `Pegawai(String nama, String idPegawai, String posisi)` — Constructor untuk mengisi data dasar saat objek dibuat.
- `getNama()`, `setNama(String)` — Akses baca/tulis terenkapsulasi untuk `nama`.
- `getIdPegawai()`, `setIdPegawai(String)` — Akses baca/tulis terenkapsulasi untuk `idPegawai`.
- `getPosisi()`, `setPosisi(String)` — Akses baca/tulis terenkapsulasi untuk `posisi`.
- `hitungGaji()` — Kontrak abstrak untuk menghitung gaji tiap jenis pegawai.
- `getJenisPegawai()` — Kontrak abstrak untuk mengembalikan nama kategori pegawai.
- `formatRupiah(double)` — Mengonversi angka `double` ke format Rupiah Indonesia.
- `tampilkanInfo()` — Mencetak ringkasan data dan total gaji pegawai.

---

## 2. File `src/PegawaiTetap.java` (Subclass Pegawai Tetap)

### Penjelasan Per Baris

| Baris | Kode | Penjelasan |
| --- | --- | --- |
| 1–4 | `/** ... */` | Javadoc yang menjelaskan peran subclass `PegawaiTetap`. |
| 5 | `public class PegawaiTetap extends Pegawai {` | Mendeklarasikan class `PegawaiTetap` sebagai turunan (`extends`) dari superclass `Pegawai`. |
| 7 | `private double gajiBulanan;` | Atribut tambahan khusus pegawai tetap untuk menyimpan gaji bulanan bertipe `double`. |
| 17 | `public PegawaiTetap(String nama, String idPegawai, String posisi, double gajiBulanan) {` | **Constructor** `PegawaiTetap` yang menerima 3 data dasar ditambah 1 data khusus (`gajiBulanan`). |
| 19 | `super(nama, idPegawai, posisi);` | Memanggil constructor milik superclass `Pegawai` untuk menginisialisasi `nama`, `idPegawai`, dan `posisi`. Wajib menjadi pernyataan pertama di constructor anak. |
| 20–22 | `if (gajiBulanan < 0) { throw ... }` | Validasi agar gaji bulanan tidak boleh bernilai negatif. |
| 23 | `this.gajiBulanan = gajiBulanan;` | Menginisialisasi atribut `gajiBulanan` milik objek `PegawaiTetap`. |
| 27–29 | `public double getGajiBulanan() { return gajiBulanan; }` | **Getter** untuk membaca nilai `gajiBulanan`. |
| 32–37 | `public void setGajiBulanan(double gajiBulanan) { ... }` | **Setter** untuk mengubah `gajiBulanan` dengan validasi tidak negatif. |
| 45 | `@Override` | Anotasi penanda bahwa method di bawahnya mengimplementasikan/menimpa method dari superclass `Pegawai`. |
| 46–48 | `public double hitungGaji() { return gajiBulanan; }` | Implementasi abstract method `hitungGaji()`. Untuk pegawai tetap, total gaji langsung sama dengan `gajiBulanan`. |
| 55–58 | `@Override public String getJenisPegawai() { return "Pegawai Tetap"; }` | Implementasi abstract method `getJenisPegawai()` yang mengembalikan teks `"Pegawai Tetap"`. |
| 63–67 | `@Override public void tampilkanInfo() { ... }` | Menimpa (`override`) method `tampilkanInfo()` dari `Pegawai`. Baris 65 memanggil `super.tampilkanInfo()` untuk mencetak data dasar, lalu baris 66 menambahkan baris keterangan khusus gaji tetap bulanan. |

### Ringkasan Fungsi/Method di `PegawaiTetap.java`
- `PegawaiTetap(String, String, String, double)` — Constructor untuk inisialisasi data induk dan `gajiBulanan`.
- `getGajiBulanan()`, `setGajiBulanan(double)` — Getter dan setter bervalidasi untuk `gajiBulanan`.
- `hitungGaji()` — Mengembalikan nilai `gajiBulanan`.
- `getJenisPegawai()` — Mengembalikan `"Pegawai Tetap"`.
- `tampilkanInfo()` — Memperluas tampilan informasi dasar dengan keterangan gaji bulanan.

---

## 3. File `src/PegawaiHarian.java` (Subclass Pegawai Harian)

### Penjelasan Per Baris

| Baris | Kode | Penjelasan |
| --- | --- | --- |
| 1–4 | `/** ... */` | Javadoc yang menjelaskan peran subclass `PegawaiHarian`. |
| 5 | `public class PegawaiHarian extends Pegawai {` | Mendeklarasikan class `PegawaiHarian` sebagai turunan (`extends`) dari superclass `Pegawai`. |
| 7 | `private int jamKerja;` | Atribut tambahan khusus pegawai harian untuk menyimpan total jam kerja (bilangan bulat `int`). |
| 8 | `private double upahPerJam;` | Atribut tambahan khusus pegawai harian untuk menyimpan tarif upah per jam (`double`). |
| 19 | `public PegawaiHarian(String nama, String idPegawai, String posisi, int jamKerja, double upahPerJam) {` | **Constructor** `PegawaiHarian` yang menerima 3 data dasar ditambah `jamKerja` dan `upahPerJam`. |
| 21 | `super(nama, idPegawai, posisi);` | Memanggil constructor superclass `Pegawai` untuk menginisialisasi atribut dasar. |
| 22–24 | `if (jamKerja < 0) { throw ... }` | Validasi agar `jamKerja` tidak bernilai negatif. |
| 25–27 | `if (upahPerJam < 0) { throw ... }` | Validasi agar `upahPerJam` tidak bernilai negatif. |
| 28–29 | `this.jamKerja = jamKerja; this.upahPerJam = upahPerJam;` | Menginisialisasi kedua atribut khusus `PegawaiHarian`. |
| 33–35 | `public int getJamKerja() { return jamKerja; }` | **Getter** untuk membaca `jamKerja`. |
| 38–43 | `public void setJamKerja(int jamKerja) { ... }` | **Setter** untuk mengubah `jamKerja` dengan validasi tidak negatif. |
| 46–48 | `public double getUpahPerJam() { return upahPerJam; }` | **Getter** untuk membaca `upahPerJam`. |
| 51–56 | `public void setUpahPerJam(double upahPerJam) { ... }` | **Setter** untuk mengubah `upahPerJam` dengan validasi tidak negatif. |
| 64–67 | `@Override public double hitungGaji() { return jamKerja * upahPerJam; }` | Implementasi abstract method `hitungGaji()`. Total gaji pegawai harian dihitung dari perkalian `jamKerja * upahPerJam`. |
| 74–77 | `@Override public String getJenisPegawai() { return "Pegawai Harian"; }` | Implementasi abstract method `getJenisPegawai()` yang mengembalikan `"Pegawai Harian"`. |
| 82–86 | `@Override public void tampilkanInfo() { ... }` | Menimpa `tampilkanInfo()` dengan memanggil `super.tampilkanInfo()` terlebih dahulu (baris 84), lalu mencetak rincian perhitungan jam kerja dikali upah per jam (baris 85). |

### Ringkasan Fungsi/Method di `PegawaiHarian.java`
- `PegawaiHarian(String, String, String, int, double)` — Constructor untuk inisialisasi data induk, `jamKerja`, dan `upahPerJam`.
- `getJamKerja()`, `setJamKerja(int)` — Getter dan setter bervalidasi untuk `jamKerja`.
- `getUpahPerJam()`, `setUpahPerJam(double)` — Getter dan setter bervalidasi untuk `upahPerJam`.
- `hitungGaji()` — Menghitung dan mengembalikan `jamKerja * upahPerJam`.
- `getJenisPegawai()` — Mengembalikan `"Pegawai Harian"`.
- `tampilkanInfo()` — Memperluas tampilan informasi dasar dengan rincian jam kerja dan tarif per jam.

---

## 4. File `src/Main.java` (Program Utama & Demonstrasi Polymorphism)

### Penjelasan Per Baris

| Baris | Kode | Penjelasan |
| --- | --- | --- |
| 1–2 | `import java.text.NumberFormat; import java.util.Locale;` | Mengimpor class untuk memformat total pengeluaran gaji toko ke dalam format Rupiah. |
| 8 | `public class Main {` | Mendeklarasikan class utama `Main` sebagai titik masuk eksekusi program. |
| 9 | `public static void main(String[] args) {` | Method `main` standar Java yang pertama kali dijalankan oleh JVM. |
| 11 | `Pegawai[] daftarPegawai = new Pegawai[4];` | **Kunci Polymorphism:** Membuat array bertipe referensi superclass `Pegawai` berkapasitas 4 elemen. Array ini mampu menampung objek dari berbagai subclass (`PegawaiTetap` maupun `PegawaiHarian`). |
| 14–15 | `daftarPegawai[0] = new PegawaiTetap(...);` dst. | Membuat dua objek `PegawaiTetap` (Budi Santoso dan Siti Rahmawati) lalu menyimpannya ke array bertipe `Pegawai` (*upcasting*). |
| 18–19 | `daftarPegawai[2] = new PegawaiHarian(...);` dst. | Membuat dua objek `PegawaiHarian` (Andi Pratama dan Dewi Lestari) lalu menyimpannya ke array bertipe `Pegawai` (*upcasting*). |
| 22–24 | `System.out.println(...);` | Mencetak judul/header tampilan program agar output terlihat rapi. |
| 26 | `double totalPengeluaranGaji = 0;` | Variabel akumulator untuk menjumlahkan total gaji seluruh pegawai di toko. |
| 29 | `for (int i = 0; i < daftarPegawai.length; i++) {` | Melakukan perulangan untuk memproses setiap elemen dalam `daftarPegawai`. |
| 30 | `Pegawai pegawai = daftarPegawai[i];` | Mengambil elemen ke-`i` dengan tipe referensi `Pegawai`. |
| 31–32 | `System.out.println("\n[Pegawai #" + (i + 1) + "]");` dst. | Mencetak nomor urut pegawai (dimulai dari 1) dan garis pemisah. |
| 33 | `pegawai.tampilkanInfo();` | **Pemanggilan Polimorfik:** Meskipun variabel `pegawai` bertipe `Pegawai`, Java secara otomatis memanggil `tampilkanInfo()` milik `PegawaiTetap` jika objeknya `PegawaiTetap`, atau milik `PegawaiHarian` jika objeknya `PegawaiHarian`. |
| 36 | `totalPengeluaranGaji += pegawai.hitungGaji();` | **Pemanggilan Polimorfik:** Memanggil `hitungGaji()` melalui referensi `Pegawai`. Untuk `PegawaiTetap` akan mengembalikan `gajiBulanan`, sedangkan untuk `PegawaiHarian` akan menghitung `jamKerja * upahPerJam`, lalu menambahkannya ke `totalPengeluaranGaji`. |
| 40 | `NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));` | Membuat formatter mata uang Rupiah Indonesia. |
| 41–44 | `System.out.println(...);` | Menampilkan ringkasan jumlah pegawai (`4 orang`) dan total pengeluaran gaji seluruh toko (`Rp15.900.000,00`). |

### Ringkasan Fungsi/Method di `Main.java`
- `main(String[] args)` — Menginstansiasi objek `PegawaiTetap` dan `PegawaiHarian` ke dalam array referensi `Pegawai[]`, menampilkan informasi tiap pegawai secara polimorfik, serta menghitung dan menampilkan total pengeluaran gaji toko.

---

## Pemetaan Terhadap Rubrik Penilaian UTS

| No | Komponen Rubrik | Implementasi di Source Code |
| --- | --- | --- |
| 1 | Pembuatan Superclass (`Pegawai`) | `src/Pegawai.java` memiliki atribut `private` (`nama`, `idPegawai`, `posisi`), constructor, getter/setter bervalidasi, dan helper `protected`. |
| 2 | Abstract Class & Method | `public abstract class Pegawai` dan `public abstract double hitungGaji();` pada `src/Pegawai.java`. |
| 3 | Pewarisan (Inheritance) | `PegawaiTetap extends Pegawai` dan `PegawaiHarian extends Pegawai`. |
| 4 | Constructor Anak Class | Constructor `PegawaiTetap` dan `PegawaiHarian` memanggil `super(nama, idPegawai, posisi)` dan menginisialisasi atribut tambahan masing-masing. |
| 5 | Polymorphism | `Pegawai[] daftarPegawai` di `src/Main.java` menyimpan objek kedua subclass dan memanggil `tampilkanInfo()` serta `hitungGaji()` secara polimorfik. |
| 6 | Output Program | Menampilkan ID, Nama, Posisi, Jenis Pegawai, Total Gaji (format Rupiah), Keterangan, dan Ringkasan Total Pengeluaran Gaji secara rapi. |
| 7 | Presentasi | Didukung penuh oleh dokumen `PENJELASAN_KODE.md` ini sebagai panduan penjelasan setiap baris dan fungsi. |
