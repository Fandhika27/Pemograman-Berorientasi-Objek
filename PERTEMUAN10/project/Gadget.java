package PERTEMUAN10.project;

public class Gadget {
    private String namaGadget;
    private String kapasitas;
    private int totalHarga;

    // METHOD OVERLOADING 1: Menghitung harga dengan parameter device & jumlah saja (kapasitas default)
    public void hitungHarga(int pilihDevice, int jumlah) {
        hitungHarga(pilihDevice, jumlah, 4); // Memanggil versi 3 parameter dengan default 128GB
    }

    // METHOD OVERLOADING 2: Nama method sama, namun memiliki 3 parameter (+ pilihStorage)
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
        } else {
            namaGadget = "AirPods Pro 3";
            totalHarga = 2000000;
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
        }

        totalHarga = totalHarga * jumlah;
    }

    public int getTotalHarga() {
        return totalHarga;
    }

    // Parameter bertipe superclass 'Pelanggan' dapat menerima objek Pelanggan, Member, maupun vipMember
    public void cetakStruk(Pelanggan pembeli) {
        // Pemanggilan polimorfik: Java otomatis memanggil method sesuai objek aslinya
        int potongan = pembeli.hitungDiskon(totalHarga);
        int garansi = pembeli.getMasaGaransi();
        totalHarga = Math.max(0, totalHarga - potongan);

        System.out.println("\n=== STRUK PEMBELIAN GADGET ===");
        System.out.println("Nama Pembeli : " + pembeli.getNamaPelanggan() + " (" + pembeli.getTipeMember() + ")");
        System.out.println("No. HP       : " + pembeli.getNoHP());
        System.out.println("--------------------------------");
        System.out.println("Nama Gadget  : " + namaGadget);
        System.out.println("Kapasitas    : " + kapasitas);
        System.out.println("Garansi      : " + garansi + " Tahun");
        System.out.println("Potongan     : Rp " + potongan);
        System.out.println("Total Harga  : Rp " + totalHarga);
        System.out.println("================================\n");
    }
}