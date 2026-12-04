package PERTEMUAN10;

public class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void bergerak() {
        System.out.println(nama + " sedang bergerak.");
    }
}