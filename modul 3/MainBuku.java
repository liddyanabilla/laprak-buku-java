/* 
Mauliddya Nabilla Tri Aprillyani
255150701111009
*/

public class MainBuku {
    public static void main(String[] args) {

        // =========================
        // 1. Membuat Object Buku
        // =========================
        Buku b1 = new Buku(
                "Dilan 1990",
                "Pidi Baiq",
                "Novel",
                "Cerita tentang kisah cinta remaja di SMA Bandung"
        );

        Buku b2 = new Buku(
                "Dilan 1991",
                "Pidi Baiq",
                "Novel",
                "Lanjutan kisah cinta Dilan dan Milea"
        );

        // =========================
        // 2. Menampilkan Data Buku
        // =========================
        System.out.println("=== DATA BUKU 1 ===");
        b1.display();

        System.out.println("\n=== DATA BUKU 2 ===");
        b2.display();

        // =========================
        // 3. Cek Kesamaan
        // =========================
        System.out.println("\nTingkat kesamaan: " + b1.cekKesamaan(b2) + "%");

        // =========================
        // 4. Copy Object
        // =========================
        Buku b3 = b1.copy();

        System.out.println("\n=== HASIL COPY OBJECT ===");
        b3.display();

        // =========================
        // 5. Simpan ke File
        // =========================
        b1.simpanFile("dataBuku.txt");
        System.out.println("\nData buku berhasil disimpan ke file.");

        // =========================
        // 6. Baca dari File
        // =========================
        Buku b4 = new Buku("", "", "", "");
        b4.bacaFile("dataBuku.txt");

        System.out.println("\n=== DATA HASIL BACA FILE ===");
        b4.display();

        // =========================
        // 7. Hitung Royalti
        // =========================
        b1.setJumlahTerjual(100);

        double royalti1 = b1.hitungRoyalti(50000);
        double royalti2 = b1.hitungRoyalti(50000, 15);

        System.out.println("\n=== PERHITUNGAN ROYALTI ===");
        System.out.println("Royalti 10%  : " + royalti1);
        System.out.println("Royalti 15%  : " + royalti2);

        // =========================
        // 8. Penutup
        // =========================
        System.out.println("\nProgram selesai dijalankan.");
    }
}