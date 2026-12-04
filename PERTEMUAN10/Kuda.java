package PERTEMUAN10;

public class Kuda extends Hewan {
    public Kuda(String nama) {
        super(nama);
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " berlari kencang di daratan dengan empat kaki.");
    }
}