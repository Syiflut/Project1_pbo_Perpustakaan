package com.example.project1_pbo;


public class Anggota { // Nama Class diubah menjadi huruf kapital (Anggota)
    String idAnggota;    // Atribut idAnggota (huruf kecil)
    String nama;

    // konstruktor
    public Anggota(String idAnggota, String nama) { // Nama Konstruktor diubah (Anggota)
        this.idAnggota = idAnggota;    // Diperbaiki: idAnggota konsisten
        this.nama = nama;
    }

    // method untuk menampilkan nama anggota
    public void tampilkanInfo() {
        System.out.println("---------------------------------");
        System.out.println("idAnggota      : " + idAnggota);
        System.out.println("nama           : " + nama);
        System.out.println("---------------------------------");
    }

    // Pindahkan method main ke sini
    public static void main(String [] args) {
        // membuat objek pertama
        Anggota anggota1 = new Anggota("24552011012", "Aldy Saputra"); // Konsisten & diisi parameter

        System.out.println("--- Anggota 1 (Status awal) ---");
        anggota1.tampilkanInfo();
    }
}

