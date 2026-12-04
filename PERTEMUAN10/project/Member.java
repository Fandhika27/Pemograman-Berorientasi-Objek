package PERTEMUAN10.project;

public class Member extends Pelanggan {
    public Member(String nama, String no) {
        super(nama, no);
        this.tipeMember = "Member";
    }

    // METHOD OVERRIDING: Mengubah perilaku perhitungan diskon khusus Member
    @Override
    public int hitungDiskon(int totalBelanja) {
        return 250000; // Diskon tetap Rp 250.000 untuk Member biasa
    }
}