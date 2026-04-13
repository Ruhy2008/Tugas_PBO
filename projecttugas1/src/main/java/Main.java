import akademi.MataKuliah;
public class Main {
     public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa("2410010325", "Muhammad Nabil Ali", 3.85, 4);
        mhs1.infoMahasiswa();
        
        System.out.println(); 

        MataKuliah mk1 = new MataKuliah("PBO", "Pemrograman Berbasis Object");
        mk1.infoMataKuliah();
    }
    
}
