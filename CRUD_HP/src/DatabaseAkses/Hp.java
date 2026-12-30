package DatabaseAkses;

public class Hp {
    // Atribut untuk menyimpan nilai setiap hp.
    private final String kode;
    private final String nama;
    private final long harga;

    // Constructor mengisi atribut saat objek Hp dibuat.
    public Hp(String kode, String nama, long harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    // Getter digunakan class lain untuk membaca nilai atribut.
    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public long getHarga() { return harga; }
}
