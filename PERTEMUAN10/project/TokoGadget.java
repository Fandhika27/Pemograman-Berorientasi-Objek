package PERTEMUAN10.project;

import java.util.Scanner;

public class TokoGadget {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String lanjutBeli = "y";
        int totalSemuaBelanja = 0;

        System.out.println("=== Selamat datang di Gadget Dunia ===");
        System.out.print("Masukkan Nama Anda: ");
        String namaInput = input.nextLine();
        System.out.print("Masukkan Nomor HP Anda: ");
        String noHPInput = input.nextLine();

        System.out.println("\nPilih Tipe Keanggotaan:");
        System.out.println("1. Reguler (Non-Member)");
        System.out.println("2. Member (Diskon Rp 250.000)");
        System.out.println("3. VIP Member (Diskon Rp 1.000.000 & Garansi 2 Tahun)");
        System.out.print("Masukkan pilihan (1-3): ");
        int tipe = input.nextInt();
        input.nextLine();

        // Polymorphism: Satu variabel referensi 'Pelanggan' menampung berbagai bentuk objek anak
        Pelanggan pembeli;
        if (tipe == 2) {
            pembeli = new Member(namaInput, noHPInput);
        } else if (tipe == 3) {
            pembeli = new VIPMember(namaInput, noHPInput);
        } else {
            pembeli = new Pelanggan(namaInput, noHPInput);
        }
        // Polymorphism: Satu variabel referensi 'Pelanggan' menampung berbagai bentuk objek anak

        
        while (lanjutBeli.equalsIgnoreCase("y")) {
            System.out.println("\nPilih Gadget yang ingin dibeli:");
            System.out.println("1. iPhone 17 Pro Max");
            System.out.println("2. iPad Gen 10");
            System.out.println("3. Macbook Pro 2024");
            System.out.println("4. Apple Watch Series 10");
            System.out.println("5. AirPods Pro 3");
            System.out.print("Masukkan pilihan (1-5): ");
            int pilihDevice = input.nextInt();

            System.out.print("Masukkan jumlah Gadget yang ingin dibeli: ");
            int jumlah = input.nextInt();

            Gadget pesanan = new Gadget();

            if (pilihDevice == 5) {
                pesanan.hitungHarga(pilihDevice, jumlah);
            } else {
                System.out.print("Pilih kapasitas (1. 1TB, 2. 512GB, 3. 256GB, 4. 128GB): ");
                int pilihStorage = input.nextInt();
                pesanan.hitungHarga(pilihDevice, jumlah, pilihStorage);
            }
            input.nextLine();
            // Jika memilih AirPods Pro 3 gunakan method overloading 2 parameter (tanpa opsi kapasitas)

            pesanan.cetakStruk(pembeli);
            totalSemuaBelanja += pesanan.getTotalHarga();

            System.out.print("Apakah Anda ingin membeli gadget lain? (y/n): ");
            lanjutBeli = input.nextLine();
        }

        System.out.println("\n====================================");
        System.out.println("TOTAL KESELURUHAN BELANJA: Rp " + totalSemuaBelanja);
        System.out.println("Terima kasih " + pembeli.getNamaPelanggan() + " (" + pembeli.getTipeMember() + ")!");
        System.out.println("====================================");

        input.close();
    }
}