/**
 * Subclass PegawaiHarian yang mewarisi abstract class Pegawai.
 * Merepresentasikan pegawai harian toko dengan sistem upah berdasarkan jam kerja.
 */
public class PegawaiHarian extends Pegawai {
    // Atribut tambahan khusus PegawaiHarian
    private int jamKerja;
    private double upahPerJam;

    /**
     * Constructor PegawaiHarian untuk menginisialisasi atribut superclass dan subclass.
     *
     * @param nama       Nama lengkap pegawai
     * @param idPegawai  ID unik pegawai
     * @param posisi     Jabatan/posisi pegawai
     * @param jamKerja   Total jam kerja pegawai
     * @param upahPerJam Upah yang dibayarkan per jam kerja
     */
    public PegawaiHarian(String nama, String idPegawai, String posisi, int jamKerja, double upahPerJam) {
        // Memanggil constructor superclass Pegawai
        super(nama, idPegawai, posisi);
        if (jamKerja < 0) {
            throw new IllegalArgumentException("Jam kerja tidak boleh negatif.");
        }
        if (upahPerJam < 0) {
            throw new IllegalArgumentException("Upah per jam tidak boleh negatif.");
        }
        this.jamKerja = jamKerja;
        this.upahPerJam = upahPerJam;
    }

    // Getter untuk atribut jamKerja
    public int getJamKerja() {
        return jamKerja;
    }

    // Setter untuk atribut jamKerja dengan validasi tidak negatif
    public void setJamKerja(int jamKerja) {
        if (jamKerja < 0) {
            throw new IllegalArgumentException("Jam kerja tidak boleh negatif.");
        }
        this.jamKerja = jamKerja;
    }

    // Getter untuk atribut upahPerJam
    public double getUpahPerJam() {
        return upahPerJam;
    }

    // Setter untuk atribut upahPerJam dengan validasi tidak negatif
    public void setUpahPerJam(double upahPerJam) {
        if (upahPerJam < 0) {
            throw new IllegalArgumentException("Upah per jam tidak boleh negatif.");
        }
        this.upahPerJam = upahPerJam;
    }

    /**
     * Implementasi abstract method hitungGaji() dari superclass Pegawai.
     * Gaji pegawai harian dihitung dari jamKerja dikalikan upahPerJam.
     *
     * @return Total gaji pegawai harian
     */
    @Override
    public double hitungGaji() {
        return jamKerja * upahPerJam;
    }

    /**
     * Implementasi abstract method getJenisPegawai().
     *
     * @return Label jenis "Pegawai Harian"
     */
    @Override
    public String getJenisPegawai() {
        return "Pegawai Harian";
    }

    /**
     * Override tampilkanInfo() untuk menambahkan rincian jam kerja dan upah per jam.
     */
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Keterangan    : " + jamKerja + " jam x " + formatRupiah(upahPerJam) + "/jam");
    }
}
