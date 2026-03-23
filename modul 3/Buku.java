/* 
Mauliddya Nabilla Tri Aprillyani
255150701111009
*/

import java.io.*;

public class Buku {

    private String judul;
    private String penulis;
    private String kategori;
    private String sinopsis;

    // tambahan untuk royalti
    private int jumlahTerjual = 0;

    public Buku(String judul, String penulis, String kategori, String sinopsis) {
        this.judul = judul;
        this.penulis = penulis;
        this.kategori = kategori;
        this.sinopsis = sinopsis;
    }

    // =====================
    // METHOD TAMBAHAN
    // =====================

    // 1. bacaFile
    public void bacaFile(String pathFile) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(pathFile));
            String data = br.readLine();
            br.close();

            // format: judul;penulis;kategori;sinopsis
            String[] bagian = data.split(";");

            this.judul = bagian[0];
            this.penulis = bagian[1];
            this.kategori = bagian[2];
            this.sinopsis = bagian[3];

        } catch (Exception e) {
            System.out.println("Error baca file: " + e.getMessage());
        }
    }

    // 2. simpanFile
    public void simpanFile(String namaFile) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile));

            // format sama seperti baca
            bw.write(judul + ";" + penulis + ";" + kategori + ";" + sinopsis);

            bw.close();

        } catch (Exception e) {
            System.out.println("Error simpan file: " + e.getMessage());
        }
    }

    // setter jumlah terjual (biar bisa dipakai di main)
    public void setJumlahTerjual(int jumlah) {
        this.jumlahTerjual = jumlah;
    }

    // 3. hitungRoyalti (1 parameter 10%)
    public double hitungRoyalti(double hargaBuku) {
        return 0.10 * hargaBuku * jumlahTerjual;
    }

    // 4. hitungRoyalti (2 parameter persen bebas)
    public double hitungRoyalti(double hargaBuku, double persen) {
        return (persen / 100) * hargaBuku * jumlahTerjual;
    }

    public int hitungJumlahKata() {
        String[] kata = sinopsis.split(" ");
        return kata.length;
    }

    public double cekKesamaan(Buku bukuLain) {
        int sama = 0;
        int total = 4;

        if (this.judul.equalsIgnoreCase(bukuLain.judul)) sama++;
        if (this.penulis.equalsIgnoreCase(bukuLain.penulis)) sama++;
        if (this.kategori.equalsIgnoreCase(bukuLain.kategori)) sama++;
        if (this.sinopsis.equalsIgnoreCase(bukuLain.sinopsis)) sama++;

        return (sama * 100.0) / total;
    }

    public Buku copy() {
        return new Buku(this.judul, this.penulis, this.kategori, this.sinopsis);
    }

    public void display() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Kategori: " + kategori);
        System.out.println("Sinopsis: " + sinopsis);
        System.out.println("Jumlah kata sinopsis: " + hitungJumlahKata());
    }
}