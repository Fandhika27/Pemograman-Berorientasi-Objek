package PERTEMUAN10;

public class Elang extends Hewan {
    public Elang(String nama) {
        super(nama);
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " terbang tinggi di langit menggunakan sayap.");
    }
}