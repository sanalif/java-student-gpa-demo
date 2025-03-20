public class Main {
    public static void main(String[] args) {
        Mahasiswa mahasiswa1 = new Mahasiswa("Budi Santoso", "12345678", "Informatika", 3.2);
        Mahasiswa mahasiswa2 = new Mahasiswa("Ani Wijaya", "87654321", "Sistem Informasi", 2.8);

        System.out.println("Data Mahasiswa 1:");
        mahasiswa1.tampilkanInfo();
        System.out.println("Lulus: " + mahasiswa1.cekLulus());

        System.out.println("\nData Mahasiswa 2:");
        mahasiswa2.tampilkanInfo();
        System.out.println("Lulus: " + mahasiswa2.cekLulus());
    }
}
