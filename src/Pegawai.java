import java.text.NumberFormat;
import java.util.Locale;

/**
 * Abstract Superclass Pegawai
 * Merepresentasikan data dasar dan perilaku umum setiap pegawai di toko.
 */
public abstract class Pegawai {
    // Atribut dasar pegawai dengan access modifier private (Enkapsulasi)
    private String nama;
    private String idPegawai;
    private String posisi;

    /**
     * Constructor untuk menginisialisasi data dasar pegawai.
     *
     * @param nama      Nama lengkap pegawai
     * @param idPegawai ID unik pegawai
     * @param posisi    Jabatan atau posisi pegawai di toko
     */
    public Pegawai(String nama, String idPegawai, String posisi) {
        this.nama = nama;
        this.idPegawai = idPegawai;
        this.posisi = posisi;
    }

    // Getter dan Setter untuk atribut nama
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pegawai tidak boleh kosong.");
        }
        this.nama = nama;
    }

    // Getter dan Setter untuk atribut idPegawai
    public String getIdPegawai() {
        return idPegawai;
    }

    public void setIdPegawai(String idPegawai) {
        if (idPegawai == null || idPegawai.trim().isEmpty()) {
            throw new IllegalArgumentException("ID pegawai tidak boleh kosong.");
        }
        this.idPegawai = idPegawai;
    }

    // Getter dan Setter untuk atribut posisi
    public String getPosisi() {
        return posisi;
    }

    public void setPosisi(String posisi) {
        if (posisi == null || posisi.trim().isEmpty()) {
            throw new IllegalArgumentException("Posisi pegawai tidak boleh kosong.");
        }
        this.posisi = posisi;
    }

    /**
     * Abstract method untuk menghitung total gaji pegawai.
     * Wajib diimplementasikan (override) oleh setiap subclass.
     *
     * @return Total gaji pegawai dalam satuan Rupiah
     */
    public abstract double hitungGaji();

    /**
     * Method untuk mendapatkan jenis pegawai.
     * Dapat di-override oleh subclass untuk menampilkan kategori spesifik.
     *
     * @return String jenis pegawai
     */
    public abstract String getJenisPegawai();

    /**
     * Helper method dengan access modifier protected agar dapat digunakan
     * oleh superclass maupun subclass untuk memformat nominal ke Rupiah.
     *
     * @param nominal Nilai uang yang akan diformat
     * @return String nominal dalam format mata uang Rupiah (IDR)
     */
    protected String formatRupiah(double nominal) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        return formatter.format(nominal);
    }

    /**
     * Menampilkan informasi lengkap pegawai secara rapi.
     * Memanggil method hitungGaji() dan getJenisPegawai() secara polimorfik.
     */
    public void tampilkanInfo() {
        System.out.println("ID Pegawai    : " + idPegawai);
        System.out.println("Nama          : " + nama);
        System.out.println("Posisi        : " + posisi);
        System.out.println("Jenis Pegawai : " + getJenisPegawai());
        System.out.println("Total Gaji    : " + formatRupiah(hitungGaji()));
    }
}
