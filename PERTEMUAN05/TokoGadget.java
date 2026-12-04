package PERTEMUAN5;

import java.util.Scanner;

class Pelanggan {
    
    private String namaPelanggan;
    private String noHP;
    private String statusMember;

    public Pelanggan(String namaPelanggan, String noHP, String statusMember) {
        this.namaPelanggan = namaPelanggan;
        this.noHP = noHP;
        this.statusMember = statusMember;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        if (namaPelanggan != null && !namaPelanggan.trim().isEmpty()) {
            this.namaPelanggan = namaPelanggan;
        } else {
            this.namaPelanggan = "Pelanggan Umum";
        }
    }

    public void setNoHP(String noHP) {
        this.noHP = noHP;
    }

    public void setStatusMember(String statusMember) {
        this.statusMember = statusMember;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getNoHP() {
        return noHP;
    }

    public String getStatusMember() {
        return statusMember;
    }
}


class Gadget {
    private String namaGadget;
    private String kapasitas;
    private int hargaSatuan;
    private int jumlahBeli;

    public void setDetailGadget(int pilihDevice, int pilihStorage) {
        if (pilihDevice == 1) {
            this.namaGadget = "iPhone 17 Pro Max";
            this.hargaSatuan = 35000000;
        } else if (pilihDevice == 2) {
            this.namaGadget = "iPad Gen 10";
            this.hargaSatuan = 15000000;
        } else if (pilihDevice == 3) {
            this.namaGadget = "Macbook Pro 2024";
            this.hargaSatuan = 25000000;
        } else if (pilihDevice == 4) {
            this.namaGadget = "Apple Watch Series 10";
            this.hargaSatuan = 10000000;
        } else {
            this.namaGadget = "AirPods Pro 3";
            this.hargaSatuan = 2000000;
        }

        if (pilihStorage == 1) {
            this.kapasitas = "1TB";
            this.hargaSatuan += 9000000;
        } else if (pilihStorage == 2) {
            this.kapasitas = "512GB";
            this.hargaSatuan += 4000000;
        } else if (pilihStorage == 3) {
            this.kapasitas = "256GB";
            this.hargaSatuan += 2000000;
        } else {
            this.kapasitas = "128GB";
        }
    }

    public void setJumlahBeli(int jumlahBeli) {
        if (jumlahBeli > 0) {
            this.jumlahBeli = jumlahBeli;
        } else {
            System.out.println("Jumlah tidak valid, otomatis diatur ke 1 unit.");
            this.jumlahBeli = 1;
        }
    }

    public String getNamaGadget() {
        return namaGadget;
    }

    public String getKapasitas() {
        return kapasitas;
    }

    public int getHargaSatuan() {
        return hargaSatuan;
    }

    public int getJumlahBeli() {
        return jumlahBeli;
    }

    public int hitungSubtotal(Pelanggan pembeli) {
        int total = this.hargaSatuan * this.jumlahBeli;
        if (pembeli.getStatusMember().equalsIgnoreCase("VIP Member")) {
            total = Math.max(0, total - 1000000); // Diskon Rp 1.000.000 untuk VIP
        }
        return total;
    }
}

public class TokoGadget {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String lanjutBeli = "y";
        int totalSemuaBelanja = 0;

        System.out.println("=== Selamat datang di Gadget Dunia ===");
        System.out.print("Masukkan Nama Anda     : ");
        String namaInput = input.nextLine();
        System.out.print("Masukkan Nomor HP Anda : ");
        String noHPInput = input.nextLine();

        Pelanggan pembeli = new Pelanggan(namaInput, noHPInput, "Reguler");
        pembeli.setNamaPelanggan(namaInput); // Memanggil Setter untuk validasi nama

        System.out.print("Apakah Anda memiliki kartu VIP Member? (y/n): ");
        String isVip = input.nextLine();
        if (isVip.equalsIgnoreCase("y")) {

            pembeli.setStatusMember("VIP Member");
        }

        while (lanjutBeli.equalsIgnoreCase("y")) {
            System.out.println("\nPilih Gadget yang ingin dibeli:");
            System.out.println("1. iPhone 17 Pro Max");
            System.out.println("2. iPad Gen 10");
            System.out.println("3. Macbook Pro 2024");
            System.out.println("4. Apple Watch Series 10");
            System.out.println("5. AirPods Pro 3");
            System.out.print("Masukkan pilihan (1-5): ");
            int pilihDevice = input.nextInt();

            System.out.print("Pilih kapasitas (1. 1TB, 2. 512GB, 3. 256GB, 4. 128GB): ");
            int pilihStorage = input.nextInt();

            System.out.print("Masukkan jumlah Gadget yang ingin dibeli: ");
            int jumlah = input.nextInt();
            input.nextLine(); 

            Gadget pesanan = new Gadget();
            pesanan.setDetailGadget(pilihDevice, pilihStorage);
            pesanan.setJumlahBeli(jumlah);

            int subtotal = pesanan.hitungSubtotal(pembeli);
            int diskon = pembeli.getStatusMember().equals("VIP Member") ? 1000000 : 0;
            totalSemuaBelanja += subtotal;

            System.out.println("\n=== STRUK TRANSAKSI ===");
            System.out.println("Nama Pembeli : " + pembeli.getNamaPelanggan() + " (" + pembeli.getStatusMember() + ")");
            System.out.println("No. HP       : " + pembeli.getNoHP());
            System.out.println("Gadget       : " + pesanan.getNamaGadget() + " (" + pesanan.getKapasitas() + ")");
            System.out.println("Harga Satuan : Rp " + pesanan.getHargaSatuan());
            System.out.println("Jumlah Unit  : " + pesanan.getJumlahBeli());
            System.out.println("Diskon VIP   : Rp " + diskon);
            System.out.println("Subtotal     : Rp " + subtotal);
            System.out.println("=======================");

            System.out.print("\nApakah Anda ingin membeli gadget lain? (y/n): ");
            lanjutBeli = input.nextLine();
        }

        System.out.println("\n====================================");
        System.out.println("TOTAL KESELURUHAN BELANJA: Rp " + totalSemuaBelanja);
        System.out.println("Terima kasih telah berbelanja, " + pembeli.getNamaPelanggan() + "!");
        System.out.println("====================================");

        input.close();
    }
}