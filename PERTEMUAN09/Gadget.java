public class Gadget {
    private String namaGadget;
    private String kapasitas;
    private int totalHarga;
    protected int masaGaransi;

    public Gadget() {
        this.namaGadget = "Belum dipilih";
        this.kapasitas = "Belum dipilih";
        this.totalHarga = 0;
        this.masaGaransi = 1; 
    }

    public void hitungHarga(int pilihDevice, int jumlah, int pilihStorage) {
        if (pilihDevice == 1) {
            namaGadget = "iPhone 17 Pro Max"; 
            totalHarga = 35000000;
        } else if (pilihDevice == 2) {
            namaGadget = "iPad Gen 10";
            totalHarga = 15000000;
        } else if (pilihDevice == 3) {
            namaGadget = "Macbook Pro 2024";
            totalHarga = 25000000;
        } else if (pilihDevice == 4) {
            namaGadget = "Apple Watch Series 10";
            totalHarga = 10000000;
        } else if (pilihDevice == 5) {
            namaGadget = "AirPods Pro 3";
            totalHarga = 2000000;
        } else {
            namaGadget = "Pilihan tidak valid!";
            totalHarga = 0; 
        } 

        if (pilihStorage == 1) {
            kapasitas = "1TB";
            totalHarga += 9000000; 
        } else if (pilihStorage == 2) {
            kapasitas = "512GB";
            totalHarga += 4000000;
        } else if (pilihStorage == 3) {
            kapasitas = "256GB";
            totalHarga += 2000000;
        } else {
            kapasitas = "128GB";
            totalHarga += 0;
        }
        
        totalHarga = totalHarga * jumlah;
    }

    public int getTotalHarga() {
        return totalHarga;
    }

    public void cetakStruk(Pelanggan pembeli) {
        System.out.println("\n=== STRUK PEMBELIAN GADGET ===");
        System.out.println("Nama Pembeli : " + pembeli.getNamaPelanggan() + " (" + pembeli.getTipeMember() + ")");
        System.out.println("No. HP       : " + pembeli.getNoHP());

        if (pembeli instanceof vipMember) {
            vipMember vip = (vipMember) pembeli;
            int potongan = vip.getDiskonVip();
            totalHarga = Math.max(0, totalHarga - potongan);
            masaGaransi = 2;
            System.out.println("Benefit VIP  : Diskon Rp " + potongan + " & Garansi 2 Tahun");
        } else if (pembeli instanceof Member) {
            Member regMember = (Member) pembeli;
            regMember.tambahPoin(50);
            System.out.println("Total Poin   : " + regMember.getPoinMember() + " Poin");
        }

        System.out.println("--------------------------------");
        System.out.println("Nama Gadget  : " + namaGadget);
        System.out.println("Kapasitas    : " + kapasitas);
        System.out.println("Garansi      : " + masaGaransi + " Tahun");
        System.out.println("Total Harga  : Rp " + totalHarga);
        System.out.println("================================\n");
    }

    public void eksekusiPesanan(Pelanggan pembeli, int pilihDevice, int jumlah, int pilihStorage) {
        hitungHarga(pilihDevice, jumlah, pilihStorage); 
        cetakStruk(pembeli); 
    }
}