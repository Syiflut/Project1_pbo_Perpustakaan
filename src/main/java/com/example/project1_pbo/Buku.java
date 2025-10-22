package com.example.project1_pbo;


public class Buku {
    // 1. ATRIBUT (Nama atribut diseragamkan ke lowercase: judul, pengarang)
    String isbn;
    String judul;
    String pengarang;
    boolean statusDipinjam = false; // Tipe Boolean sebaiknya 'boolean' (huruf kecil)

    // konstruktor
    public Buku(String isbn, String judul, String pengarang) {
        this.isbn = isbn;
        this.judul = judul;       // Konsisten: this.judul = parameter judul
        this.pengarang = pengarang; // Konsisten: this.pengarang = parameter pengarang
    }

    // method untuk menampilkan informasi buku
    public void tampilkanInfo() {
        System.out.println("---------------------------------");
        System.out.println("isbn           : " + isbn);
        System.out.println("judul          : " + judul);        // Menggunakan atribut judul (lowercase)
        System.out.println("pengarang      : " + pengarang);    // Menggunakan atribut pengarang (lowercase)

        // penampilan statusDipinjam
        String status = statusDipinjam ? "DIPINJAM" : "TERSEDIA";
        System.out.println("statusDipinjam : " + status);
        System.out.println("---------------------------------");
    }

    // Pindahkan method main ke sini
    public static void main(String [] args) {
        // membuat objek pertama
        Buku buku1 = new Buku("24552011012", "mencintaimu dalam diam", "robert");

        System.out.println("--- buku 1 (Status awal) ---");
        buku1.tampilkanInfo();
    }
}