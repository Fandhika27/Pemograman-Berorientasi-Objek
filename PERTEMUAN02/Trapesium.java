package PERTEMUAN2;

import java.util.Scanner;

public class Trapesium {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double SisiA;
        double SisiB;
        double tinggi;

        System.out.print("Masukan SisiA: ");
        SisiA = input.nextDouble();
        System.out.print("Masukan SisiB: ");
        SisiB = input.nextDouble();
        System.out.print("Masukan tinggi: ");
        tinggi = input.nextDouble();

        double luas = 0.5 * (SisiA + SisiB) * tinggi;
        System.out.println("Hasil Luas = " + luas);

        input.close();
    }
}