package PERTEMUAN10;

public class MainPolymorphism {
    public static void main(String[] args) {
        Hewan[] daftarHewan = {
            new Elang("Elang Jawa"),
            new Hiu("Hiu Martil"),
            new Ular("Ular Sanca"),
            new Kuda("Kuda Sumbawa")
        };

        for (Hewan h : daftarHewan) {
            h.bergerak();
        }
    }
}