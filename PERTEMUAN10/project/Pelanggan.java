package PERTEMUAN10.project;

public class Pelanggan {
    private String namaPelanggan;
    private String noHP;
    protected String tipeMember;

    public Pelanggan(String nama, String no) {
        this.namaPelanggan = nama;
        this.noHP = no;
        this.tipeMember = "Reguler";
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getNoHP() {
        return noHP;
    }

    public String getTipeMember() {
        return tipeMember;
    }

    // Method dasar yang akan di-OVERRIDE oleh subclass (Polymorphism)
    public int hitungDiskon(int totalBelanja) {
        return 0; // Pelanggan reguler tidak mendapat diskon
    }

    public int getMasaGaransi() {
        return 1; // Garansi standar 1 tahun
    }
}