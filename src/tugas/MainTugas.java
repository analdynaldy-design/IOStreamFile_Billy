package tugas;

// Nama : Billy Budi Analdy
// NPM  : 2410010616

public class MainTugas {

    public static void main(String[] args) {

        String[] kategori = {
            "Elektronik",
            "Makanan",
            "Minuman"
        };

        System.out.println("=== KATEGORI BARANG ===");
        for (String k : kategori) {
            System.out.println("- " + k);
        }

        System.out.println();

        Gudang gudang = new Gudang("barang.txt");

        gudang.tambahBarang(new Barang("Laptop", 8000000, 5));
        gudang.tambahBarang(new Barang("Mouse", 150000, 10));
        gudang.tambahBarang(new Barang("Keyboard", 300000, 8));
        gudang.tambahBarang(new Barang("Monitor", 2500000, 4));
        gudang.tambahBarang(new Barang("Flashdisk", 100000, 20));

        gudang.tampilkanSemua();

        System.out.println();
        gudang.simpanKeBerkas();

        System.out.println("\n=== MEMUAT DATA DARI FILE ===");

        Gudang gudangBaru = new Gudang("barang.txt");
        gudangBaru.muatDariBerkas();

        gudangBaru.tampilkanSemua();

        System.out.println("\nTotal Nilai Persediaan : Rp "
                + gudangBaru.totalNilai());
    }
}