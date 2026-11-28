package PERTEMUAN3;

import java.util.Scanner;

public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan bilangan pertama: ");
        double a = input.nextDouble();
        System.out.print("Masukan bilangan kedua: ");
        double b = input.nextDouble();

        if (a > b) {
            System.out.println("Bilangan terbesar: " + a);
        } else if (b > a) {
            System.out.println("Bilangan terbesar: " + b);
        } else {
            System.out.println("Kedua bilangan sama besar");
        }

        input.close();
    }
}