package PERTEMUAN8;

import java.util.Scanner;

class Buah {
    String color;

    void info() {
        System.out.println("Ini adalah sebuah Buah");
    }
}

class PomeFruits extends Buah {
    String taste;

    void Pomeinfo() {
        System.out.println("Ini adalah buah pome");
    }
}

class Apple extends PomeFruits {
    String name;

    void Appleinfo() {
        System.out.println("Namaku adalah " + name);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Apple a = new Apple();

        System.out.print("Nama buah  : ");
        a.name = sc.nextLine();
        System.out.print("Warna buah : ");
        a.color = sc.nextLine();
        System.out.print("Rasa buah  : ");
        a.taste = sc.nextLine();

        System.out.println("\n==== HASIL ====");
        a.info();
        a.Pomeinfo();
        a.Appleinfo();
        System.out.println("Warna      : " + a.color);
        System.out.println("Rasa       : " + a.taste);

        sc.close();
    }
}