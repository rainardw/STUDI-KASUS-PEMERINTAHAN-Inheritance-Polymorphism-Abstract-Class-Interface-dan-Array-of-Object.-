// Kelas abstrak Pejabat
public abstract class Pejabat {
    protected String nama;
    protected String jabatan;

    public Pejabat(String nama, String jabatan) {
        this.nama = nama;
        this.jabatan = jabatan;
    }

    // Method abstrak (harus diimplementasikan subclass)
    public abstract void bekerja();
    public abstract void laporan();

    // Method non-abstrak (bisa diwariskan apa adanya)
    public void infoPejabat() {
        System.out.println("Nama: " + nama);
        System.out.println("Jabatan: " + jabatan);
    }
}
