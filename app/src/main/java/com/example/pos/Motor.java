package com.example.pos;

public class Motor {
    public String nama, harga, deskripsi, mesin, transmisi, tangki, status;
    public int gambar;

    public Motor(String nama, String harga, int gambar, String status, String deskripsi, String mesin, String transmisi, String tangki) {
        this.nama = nama;
        this.harga = harga;
        this.gambar = gambar;
        this.status = status;
        this.deskripsi = deskripsi;
        this.mesin = mesin;
        this.transmisi = transmisi;
        this.tangki = tangki;
    }
}