// Kelas Presiden mewarisi Pejabat dan mengimplementasikan Pertahanan
public class Presiden extends Pejabat implements Pertahanan {

    public Presiden(String nama) {
        super(nama, "Presiden");
    }

    @Override
    public void bekerja() {
        System.out.println("Presiden membuat dan mengawasi kebijakan nasional.");
    }

    @Override
    public void laporan() {
        System.out.println("Presiden melaporkan hasil kinerja kepada rakyat.");
    }

    @Override
    public void kelolaPertahanan() {
        System.out.println("Presiden mengelola keamanan dan pertahanan negara.");
    }

    // Method khusus Presiden
    public void memimpinNegara() {
        System.out.println("Presiden sedang memimpin sidang kabinet.");
    }
}
