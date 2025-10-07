// Kelas utama untuk menjalankan program
public class MainPemerintahan {
    public static void main(String[] args) {
        // Disini array of object Pejabat
        Pejabat[] pejabat = new Pejabat[3];
        pejabat[0] = new Presiden("Prof.Dr. Hj Kurnia Dwi Surya, S.Kom., M.Fors");
        pejabat[1] = new Menteri("Anji Sohib Alawi, S.Kom., M.Kom", "Menteri Keuangan");
        pejabat[2] = new Gubernur("dr. Dzakanof Insofi, Sp.PHP");

        // Polymorphism nye disini ea jadi setiap objek memanggil method yang sesuai jenisnya
        System.out.println("=== Daftar Pejabat Pemerintah === \n");

        for (Pejabat p : pejabat) {
            p.infoPejabat();
            p.bekerja();
            p.laporan();
            System.out.println("-------------------------------------------------------------------");
        }

        // interface
        System.out.println("=== Demonstrasi Tugas Khusus ===\n");

        Presiden presiden = (Presiden) pejabat[0];
        presiden.memimpinNegara();
        presiden.kelolaPertahanan();

        Menteri menteri = (Menteri) pejabat[1];
        menteri.aturKementerian();
        menteri.aturAnggaran();

        Gubernur gubernur = (Gubernur) pejabat[2];
        gubernur.aturDaerah();
    }
}
