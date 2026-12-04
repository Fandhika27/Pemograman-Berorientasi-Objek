package PERTEMUAN4;

import java.util.Scanner;

class Pelanggan {
    String nama;
    String statusMember;

    Pelanggan(String nama, String statusMember) {
        this.nama = nama;
        this.statusMember = statusMember;
    }
}

public class TokoGadget {

    public static void tampilkanHeader(String namaPembeli) {
        System.out.println("\n=== Selamat datang di Gadget Dunia, " + namaPembeli + "! ===");
    }

    public static int hitungHargaSatuan(int pilihDevice, int pilihStorage) {
        int harga = 0;

        if (pilihDevice == 1) {
            harga = 35000000; 
        } else if (pilihDevice == 2) {
            harga = 15000000; 
        } else if (pilihDevice == 3) {
            harga = 25000000; 
        } else if (pilihDevice == 4) {
            harga = 10000000; 
        } else {
            harga = 2000000;  
        }

        if (pilihStorage == 1) {
            harga += 9000000; // 1TB
        } else if (pilihStorage == 2) {
            harga += 4000000; // 512GB
        } else if (pilihStorage == 3) {
            harga += 2000000; // 256GB
        }

        return harga; 
    }

    public static int hitungTotalRekursif(int hargaSatuan, int jumlah) {
        if (jumlah == 1) {
            return hargaSatuan; 
        } else {
            return hargaSatuan + hitungTotalRekursif(hargaSatuan, jumlah - 1); // Memanggil fungsi itu sendiri
        }
    }

    public static void cekBonusPoin(int poin) {
        poin = poin + 50;
    }

    
    public static void upgradeMemberVIP(Pelanggan pembeli) {
        pembeli.statusMember = "VIP Member";
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String lanjutBeli = "y";
        int totalSemuaBelanja = 0;

        System.out.print("Masukkan Nama Anda: ");
        String namaInput = input.nextLine();

        Pelanggan pembeli = new Pelanggan(namaInput, "Reguler");

        tampilkanHeader(pembeli.nama);

        System.out.print("Apakah Anda memiliki kartu VIP Member? (y/n): ");
        String isVip = input.nextLine();

        if (isVip.equalsIgnoreCase("y")) {
            upgradeMemberVIP(pembeli);
        }

        int poinAwal = 10;
        cekBonusPoin(poinAwal);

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

            
            int hargaSatuan = hitungHargaSatuan(pilihDevice, pilihStorage);
            int subTotal = hitungTotalRekursif(hargaSatuan, jumlah);

            int diskon = 0;
            if (pembeli.statusMember.equals("VIP Member")) {
                diskon = 1000000;
                subTotal -= diskon;
            }

            totalSemuaBelanja += subTotal;

            System.out.println("\n=== STRUK TRANSAKSI ===");
            System.out.println("Nama Pembeli : " + pembeli.nama + " (" + pembeli.statusMember + ")");
            System.out.println("Harga Satuan : Rp " + hargaSatuan);
            System.out.println("Jumlah Unit  : " + jumlah);
            System.out.println("Diskon VIP   : Rp " + diskon);
            System.out.println("Subtotal     : Rp " + subTotal);
            System.out.println("=======================");

            System.out.print("\nApakah Anda ingin membeli gadget lain? (y/n): ");
            lanjutBeli = input.nextLine();
        }

        System.out.println("\n====================================");
        System.out.println("TOTAL KESELURUHAN BELANJA: Rp " + totalSemuaBelanja);
        System.out.println("Poin Pelanggan (Pass by Value): " + poinAwal + " Poin");
        System.out.println("Terima kasih telah berbelanja, " + pembeli.nama + "!");
        System.out.println("====================================");

        input.close();
    }
}