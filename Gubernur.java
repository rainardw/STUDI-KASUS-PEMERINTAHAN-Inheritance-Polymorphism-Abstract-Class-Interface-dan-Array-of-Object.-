// Kelas Gubernur mewarisi Pejabat
public class Gubernur extends Pejabat {

    public Gubernur(String nama) {
        super(nama, "Gubernur");
    }

    @Override
    public void bekerja() {
        System.out.println("Gubernur mengatur pemerintahan daerah.");
    }

    @Override
    public void laporan() {
        System.out.println("Gubernur melaporkan hasil kinerja kepada Menteri Dalam Negeri.");
    }

    // Method khusus
    public void aturDaerah() {
        System.out.println("Gubernur sedang mengatur kebijakan daerah.");
    }
}
