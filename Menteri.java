// Kelas Menteri mewarisi Pejabat dan mengimplementasikan Keuangan
public class Menteri extends Pejabat implements Keuangan {

    // Overloading constructor
    public Menteri(String nama) {
        super(nama, "Menteri");
    }

    // Overloading constructor dengan parameter tambahan
    public Menteri(String nama, String jabatan) {
        super(nama, jabatan);
    }

    @Override
    public void bekerja() {
        System.out.println("Menteri mengatur dan mengawasi kementerian masing-masing.");
    }

    @Override
    public void laporan() {
        System.out.println("Menteri membuat laporan kepada Presiden.");
    }

    @Override
    public void aturAnggaran() {
        System.out.println("Menteri Keuangan sedang mengatur anggaran nasional.");
    }

    // Method khusus
    public void aturKementerian() {
        System.out.println("Menteri mengatur kegiatan di kementeriannya.");
    }
}
