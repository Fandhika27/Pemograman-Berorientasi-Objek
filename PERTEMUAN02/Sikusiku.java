package PERTEMUAN2;

import java.util.Scanner;

public class Sikusiku {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double SisiA;
        double SisiB;
        double SisiC;

        System.out.print("Masukan Sisi A: ");
        SisiA = input.nextDouble();
        System.out.print("Masukan Sisi B: ");
        SisiB = input.nextDouble();
        System.out.print("Masukan Sisi C: ");
        SisiC = input.nextDouble();

        double Keliling = SisiA + SisiB + SisiC;
        System.out.println("Hasil Keliling = " + Keliling);

        input.close();
    }
}