package PERTEMUAN10;

public class Hiu extends Hewan {
    public Hiu(String nama) {
        super(nama);
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " berenang cepat di laut menggunakan sirip.");
    }
}