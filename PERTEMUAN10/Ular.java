package PERTEMUAN10;

public class Ular extends Hewan {
    public Ular(String nama) {
        super(nama);
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " merayap melata di atas tanah.");
    }
}