# Sistem Kasir Toko Gadget (Implementasi Polymorphism - Pertemuan 10)

Program kasir berbasis console menggunakan bahasa Java yang mengimplementasikan konsep **Object-Oriented Programming (OOP)**, khususnya **Polymorphism** (*Method Overriding*, *Method Overloading*, dan *Upcasting*).

---

## Struktur File & Package

Seluruh file berada di dalam package `pertemuan10` (atau sesuaikan dengan nama folder project, misalnya `PERTEMUAN10.project`):

1. **`Pelanggan.java`** *(Superclass)*  
   Menyimpan identitas dasar pelanggan (`namaPelanggan`, `noHP`, `tipeMember`) serta mendefinisikan method default `hitungDiskon()` (diskon `0`) dan `getMasaGaransi()` (`1` tahun).
2. **`Member.java`** *(Subclass 1)*  
   Turunan dari `Pelanggan` yang melakukan **Method Overriding** pada `hitungDiskon()` untuk memberikan potongan tetap sebesar **Rp 250.000**.
3. **`vipMember.java`** *(Subclass 2)*  
   Turunan dari `Pelanggan` yang melakukan **Method Overriding** pada `hitungDiskon()` (potongan **Rp 1.000.000**) dan `getMasaGaransi()` (perpanjangan garansi menjadi **2 tahun**).
4. **`Gadget.java`**  
   Mengelola pilihan perangkat, kapasitas penyimpanan, dan kalkulasi harga. Menerapkan **Method Overloading** pada method `hitungHarga()`:
   - `hitungHarga(int pilihDevice, int jumlah)` → Digunakan untuk item tanpa pilihan kapasitas (otomatis `128GB`, seperti AirPods Pro 3).
   - `hitungHarga(int pilihDevice, int jumlah, int pilihStorage)` → Digunakan untuk item dengan pilihan kapasitas penyimpanan (`1TB`, `512GB`, `256GB`, `128GB`).
5. **`TokoGadget.java`** *(Main Class)*  
   Menangani alur input/output pengguna dan menerapkan **Upcasting**, di mana satu variabel referensi induk `Pelanggan pembeli` dapat menampung objek `Pelanggan`, `Member`, maupun `vipMember`.

---

## Konsep Polymorphism yang Diterapkan

| Konsep | Lokasi Implementasi | Penjelasan |
| :--- | :--- | :--- |
| **Method Overriding** | `Pelanggan`, `Member`, `vipMember` | Class anak menulis ulang method `hitungDiskon()` dan `getMasaGaransi()` milik class induk menggunakan anotasi `@Override`. |
| **Method Overloading** | `Gadget.java` | Dua method bernama sama (`hitungHarga`) dibedakan berdasarkan jumlah parameter (2 parameter vs 3 parameter). |
| **Upcasting** | `TokoGadget.java` & `Gadget.java` | Objek `Member` dan `vipMember` disimpan dalam referensi bertipe `Pelanggan`, lalu method yang sesuai otomatis dipanggil saat runtime. |

---

## Cara Menjalankan Program

1. Pastikan seluruh 5 file berada dalam satu folder package yang sama dan nama `public class` sesuai dengan nama filenya.
2. Compile dan jalankan melalui terminal dari folder induk project:
   ```bash
   javac pertemuan10/*.java
   java pertemuan10.TokoGadget