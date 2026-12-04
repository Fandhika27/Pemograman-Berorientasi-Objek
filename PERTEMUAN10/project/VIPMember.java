package PERTEMUAN10.project;

public class VIPMember extends Pelanggan {
    public VIPMember(String nama, String no) {
        super(nama, no);
        this.tipeMember = "VIP Member";
    }

    // METHOD OVERRIDING: Mengubah perilaku diskon dan garansi khusus VIP Member
    @Override
    public int hitungDiskon(int totalBelanja) {
        return 1000000; // Diskon khusus VIP Rp 1.000.000
    }

    @Override
    public int getMasaGaransi() {
        return 2; // Garansi diperpanjang menjadi 2 tahun
    }
}