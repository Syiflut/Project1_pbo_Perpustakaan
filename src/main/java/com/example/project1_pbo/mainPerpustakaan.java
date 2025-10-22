package com.example.project1_pbo;

    public class mainPerpustakaan { // Sebaiknya diganti menjadi MainPerpustakaan

        public static void main(String[] args) {

            // 1. BUAT OBJEK PERPUSTAKAAN (Asumsi konstruktor sudah benar)
            System.out.println("===== INISIALISASI SISTEM =====");
            Perpustakaan perpusKampus = new Perpustakaan("Perpustakaan Kampus Utama");

            // BUAT OBJEK BUKU & ANGGOTA (Asumsi sudah dideklarasikan di awal main)
            Buku buku1 = new Buku("101-OOP", "Dasar Pemrograman Java ", "Budi Santoso");
            Buku buku2 = new Buku("202-DB", "Pengantar Basis Data", "Syifa Lutfia");
            Anggota anggota1 = new Anggota("A001", "Aldy saputra");
            Anggota anggota2 = new Anggota("A002", "Bambang");

            // TAMBAH BUKU
            perpusKampus.tambahBuku(buku1);
            perpusKampus.tambahBuku(buku2);

            System.out.println("\n--- TAMPILKAN KOLEKSI AWAL ---");
            perpusKampus.tampilkanSemuaBuku();

            // SIMULASI PEMINJAMAN
            System.out.println("\n===== AKSI PEMINJAMAN =====");
            perpusKampus.pinjamBuku("101-OOP", anggota1); // Aksi 1: Berhasil
            perpusKampus.pinjamBuku("202-DB", anggota2);  // Aksi 2: Berhasil
            perpusKampus.pinjamBuku("101-OOP", anggota2); // Aksi 3: Gagal (Sudah dipinjam)
            perpusKampus.pinjamBuku("999-NOT", anggota1); // Aksi 4: Gagal (Tidak ditemukan)

            // TAMPILKAN KOLEKSI SETELAH PEMINJAMAN
            System.out.println("\n7. TAMPILKAN KOLEKSI SETELAH PEMINJAMAN");
            perpusKampus.tampilkanSemuaBuku();

            // TAMPILKAN LOG PEMINJAMAN
            System.out.println("\n8. TAMPILKAN LOG PEMINJAMAN");
            perpusKampus.tampilkanLogPeminjaman();

            // SIMULASI PENGEMBALIAN
            System.out.println("\n===== AKSI PENGEMBALIAN =====");
            perpusKampus.kembalikanBuku("101-OOP"); // DIPERBAIKI: Memberi parameter ISBN

            // Tampilkan status setelah dikembalikan
            perpusKampus.tampilkanSemuaBuku();
        }
    }