/**
 * Subclass PegawaiTetap yang mewarisi abstract class Pegawai.
 * Merepresentasikan pegawai tetap toko dengan sistem gaji bulanan tetap.
 */
public class PegawaiTetap extends Pegawai {
    // Atribut tambahan khusus PegawaiTetap
    private double gajiBulanan;

    /**
     * Constructor PegawaiTetap untuk menginisialisasi atribut superclass dan subclass.
     *
     * @param nama        Nama lengkap pegawai
     * @param idPegawai   ID unik pegawai
     * @param posisi      Jabatan/posisi pegawai
     * @param gajiBulanan Gaji pokok bulanan pegawai tetap
     */
    public PegawaiTetap(String nama, String idPegawai, String posisi, double gajiBulanan) {
        // Memanggil constructor superclass Pegawai
        super(nama, idPegawai, posisi);
        if (gajiBulanan < 0) {
            throw new IllegalArgumentException("Gaji bulanan tidak boleh negatif.");
        }
        this.gajiBulanan = gajiBulanan;
    }

    // Getter untuk atribut gajiBulanan
    public double getGajiBulanan() {
        return gajiBulanan;
    }

    // Setter untuk atribut gajiBulanan dengan validasi tidak negatif
    public void setGajiBulanan(double gajiBulanan) {
        if (gajiBulanan < 0) {
            throw new IllegalArgumentException("Gaji bulanan tidak boleh negatif.");
        }
        this.gajiBulanan = gajiBulanan;
    }

    /**
     * Implementasi abstract method hitungGaji() dari superclass Pegawai.
     * Gaji pegawai tetap sama dengan gaji bulanannya.
     *
     * @return Total gaji bulanan pegawai tetap
     */
    @Override
    public double hitungGaji() {
        return gajiBulanan;
    }

    /**
     * Implementasi abstract method getJenisPegawai().
     *
     * @return Label jenis "Pegawai Tetap"
     */
    @Override
    public String getJenisPegawai() {
        return "Pegawai Tetap";
    }

    /**
     * Override tampilkanInfo() untuk menambahkan informasi detail gaji bulanan.
     */
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Keterangan    : Gaji Tetap Bulanan (" + formatRupiah(gajiBulanan) + "/bulan)");
    }
}
