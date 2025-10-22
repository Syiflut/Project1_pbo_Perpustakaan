package com.example.project1_pbo;

import java.util.ArrayList; // Wajib diimpor

public class Perpustakaan {
    // Atribut (Akses Default)
    String nama;
    ArrayList<Buku> koleksiBuku;
    ArrayList<String> daftarPeminjaman;

    /**
     * Konstruktor: Menginisialisasi nama dan daftar-daftar kosong.
     */
    public Perpustakaan(String nama) { // Konstruktor wajib ada dan menerima String
        this.nama = nama;
        this.koleksiBuku = new ArrayList<>();
        this.daftarPeminjaman = new ArrayList<>();
    }

    // Method: tambahBuku (Sudah benar)
    public void tambahBuku(Buku bukuBaru) {
        koleksiBuku.add(bukuBaru);
        System.out.println("✅ Buku '" + bukuBaru.judul + "' berhasil ditambahkan ke koleksi.");
    }

    // Method: cariBuku (Tambahan, penting untuk pinjam/kembalikan)
    public Buku cariBuku(String isbnCari) {
        for (Buku buku : koleksiBuku) {
            if (buku.isbn.equals(isbnCari)) {
                return buku;
            }
        }
        return null;
    }

    // Method: pinjamBuku (Logika inti)
    public void pinjamBuku(String isbnCari, Anggota anggota) {
        Buku buku = cariBuku(isbnCari);
        if (buku == null) {
            System.out.println("❌ Buku tidak ditemukan.");
            return;
        }
        if (!buku.statusDipinjam) {
            buku.statusDipinjam = true;
            String log = anggota.idAnggota + " - " + buku.judul;
            daftarPeminjaman.add(log);
            System.out.println("✅ Peminjaman sukses: " + log);
        } else {
            System.out.println("❌ Buku sedang dipinjam.");
        }
    }

    // Method: kembalikanBuku (DIPERBAIKI agar menerima String isbnCari)
    public void kembalikanBuku(String isbnCari) { // Pastikan Anda punya method ini
        Buku buku = cariBuku(isbnCari);
        if (buku == null) {
            System.out.println("❌ Gagal: Buku dengan ISBN " + isbnCari + " tidak ditemukan.");
            return;
        }
        if (buku.statusDipinjam) {
            buku.statusDipinjam = false;
            System.out.println("✅ Pengembalian sukses: Buku '" + buku.judul + "' kini TERSEDIA.");
        } else {
            System.out.println("❌ Gagal: Buku '" + buku.judul + "' tidak dalam status dipinjam.");
        }
    }

    // Method: tampilkanSemuaBuku
    public void tampilkanSemuaBuku() {
        System.out.println("\n===== KOLEKSI BUKU DI PERPUSTAKAAN " + this.nama + " =====");
        if (koleksiBuku.isEmpty()) {
            System.out.println("Koleksi buku kosong.");
            return;
        }
        for (Buku buku : koleksiBuku) {
            buku.tampilkanInfo();
        }
    }

    // Method: tampilkanLogPeminjaman
    public void tampilkanLogPeminjaman() {
        System.out.println("\n===== LOG PEMINJAMAN =====");
        if (daftarPeminjaman.isEmpty()) {
            System.out.println("Tidak ada riwayat peminjaman.");
            return;
        }
        for (String log : daftarPeminjaman) {
            System.out.println("- " + log);
        }
    }
}