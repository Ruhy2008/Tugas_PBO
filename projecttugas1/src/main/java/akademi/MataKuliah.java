package akademi;



public class MataKuliah {
    String kodeMK;
    String namaMK;

    // Constructor untuk mengisi data mata kuliah
    public MataKuliah(String kodeMK, String namaMK) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
    }

    // Method untuk menampilkan data
    public void infoMataKuliah() {
        System.out.println("--- Data Mata Kuliah ---");
        System.out.println("Kode MK  : " + kodeMK);
        System.out.println("Nama MK  : " + namaMK);
    }
}
