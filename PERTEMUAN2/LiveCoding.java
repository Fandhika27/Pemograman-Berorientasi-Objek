package PERTEMUAN2;

import java.util.Scanner;

public class LiveCoding {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double phi = 3.14;
        System.out.print("Masukan jari-jari lingkaran: ");
        double jariJari = input.nextDouble();

        double keliling = 2 * phi * jariJari;
        System.out.println("Keliling lingkaran = " + keliling);

        input.close();
    }
}