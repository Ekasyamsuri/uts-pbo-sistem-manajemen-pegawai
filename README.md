# Sistem Manajemen Pegawai Toko (UTS Pemrograman Berorientasi Objek — IF504)

Implementasi studi kasus **Sistem Manajemen Pegawai di Sebuah Toko** menggunakan bahasa **Java** dengan menerapkan konsep **Encapsulation**, **Abstract Class & Abstract Method**, **Inheritance**, dan **Polymorphism**.

## Struktur Proyek

```text
.
├── src/
│   ├── Pegawai.java          # Abstract superclass dengan atribut dasar & abstract method hitungGaji()
│   ├── PegawaiTetap.java     # Subclass untuk pegawai tetap (atribut tambahan: gajiBulanan)
│   ├── PegawaiHarian.java    # Subclass untuk pegawai harian (atribut tambahan: jamKerja, upahPerJam)
│   └── Main.java             # Program utama untuk demonstrasi polymorphism & tampilan output
├── PENJELASAN_KODE.md        # Penjelasan detail setiap baris dan setiap fungsi source code
├── README.md                 # Dokumentasi proyek
└── .gitignore
```

## Diagram Hierarki Kelas

```text
          <<abstract>>
            Pegawai
  ------------------------------
  - nama: String
  - idPegawai: String
  - posisi: String
  ------------------------------
  + hitungGaji(): double {abstract}
  + getJenisPegawai(): String {abstract}
  + tampilkanInfo(): void
              ▲
       ┌──────┴──────┐
       │             │
 PegawaiTetap   PegawaiHarian
 ------------   -------------
 - gajiBulanan  - jamKerja
                - upahPerJam
 ------------   -------------
 + hitungGaji() + hitungGaji()
```

## Cara Kompilasi dan Menjalankan Program

Pastikan JDK (Java 8 atau lebih baru) sudah terpasang.

```bash
# 1. Kompilasi seluruh source code ke folder bin/
javac -d bin src/Pegawai.java src/PegawaiTetap.java src/PegawaiHarian.java src/Main.java

# 2. Jalankan program utama
java -cp bin Main
```

## Contoh Output Program

```text
==========================================================
           SISTEM MANAJEMEN PEGAWAI TOKO
==========================================================

[Pegawai #1]
----------------------------------------------------------
ID Pegawai    : PT-001
Nama          : Budi Santoso
Posisi        : Kepala Toko
Jenis Pegawai : Pegawai Tetap
Total Gaji    : Rp5.500.000,00
Keterangan    : Gaji Tetap Bulanan (Rp5.500.000,00/bulan)

[Pegawai #2]
----------------------------------------------------------
ID Pegawai    : PT-002
Nama          : Siti Rahmawati
Posisi        : Kasir Senior
Jenis Pegawai : Pegawai Tetap
Total Gaji    : Rp4.200.000,00
Keterangan    : Gaji Tetap Bulanan (Rp4.200.000,00/bulan)

[Pegawai #3]
----------------------------------------------------------
ID Pegawai    : PH-001
Nama          : Andi Pratama
Posisi        : Pramuniaga
Jenis Pegawai : Pegawai Harian
Total Gaji    : Rp3.500.000,00
Keterangan    : 140 jam x Rp25.000,00/jam

[Pegawai #4]
----------------------------------------------------------
ID Pegawai    : PH-002
Nama          : Dewi Lestari
Posisi        : Staf Gudang
Jenis Pegawai : Pegawai Harian
Total Gaji    : Rp2.700.000,00
Keterangan    : 120 jam x Rp22.500,00/jam

==========================================================
Jumlah Pegawai        : 4 orang
Total Pengeluaran Gaji: Rp15.900.000,00
==========================================================
```

## Penjelasan Detail Kode

Lihat file [PENJELASAN_KODE.md](PENJELASAN_KODE.md) untuk penjelasan lengkap setiap baris kode dan setiap fungsi/method.
