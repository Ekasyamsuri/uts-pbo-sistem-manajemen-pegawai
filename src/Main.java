import java.text.NumberFormat;
import java.util.Locale;

/**
 * Kelas Main untuk menjalankan Sistem Manajemen Pegawai Toko.
 * Mendemonstrasikan konsep Polymorphism menggunakan referensi superclass Pegawai.
 */
public class Main {
    public static void main(String[] args) {
        // Menggunakan referensi superclass Pegawai untuk menampung objek subclass (Polymorphism)
        Pegawai[] daftarPegawai = new Pegawai[4];

        // Inisialisasi objek PegawaiTetap
        daftarPegawai[0] = new PegawaiTetap("Budi Santoso", "PT-001", "Kepala Toko", 5500000);
        daftarPegawai[1] = new PegawaiTetap("Siti Rahmawati", "PT-002", "Kasir Senior", 4200000);

        // Inisialisasi objek PegawaiHarian
        daftarPegawai[2] = new PegawaiHarian("Andi Pratama", "PH-001", "Pramuniaga", 140, 25000);
        daftarPegawai[3] = new PegawaiHarian("Dewi Lestari", "PH-002", "Staf Gudang", 120, 22500);

        // Menampilkan header program
        System.out.println("==========================================================");
        System.out.println("           SISTEM MANAJEMEN PEGAWAI TOKO");
        System.out.println("==========================================================");

        double totalPengeluaranGaji = 0;

        // Iterasi array Pegawai dan memanggil method secara polimorfik
        for (int i = 0; i < daftarPegawai.length; i++) {
            Pegawai pegawai = daftarPegawai[i];
            System.out.println("\n[Pegawai #" + (i + 1) + "]");
            System.out.println("----------------------------------------------------------");
            pegawai.tampilkanInfo();

            // Memanggil hitungGaji() melalui referensi Pegawai (Dynamic Binding / Polymorphism)
            totalPengeluaranGaji += pegawai.hitungGaji();
        }

        // Menampilkan ringkasan total pengeluaran gaji toko
        NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        System.out.println("\n==========================================================");
        System.out.println("Jumlah Pegawai        : " + daftarPegawai.length + " orang");
        System.out.println("Total Pengeluaran Gaji: " + formatter.format(totalPengeluaranGaji));
        System.out.println("==========================================================");
    }
}
