package BeforeRefactoring;

import java.util.Scanner;

public class LaptopChek {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Sistem Pemeriksaan Kesehatan Laptop ===");
        System.out.print("Masukkan suhu CPU (°C): ");
        double suhu = sc.nextDouble();

        System.out.print("Masukkan kapasitas baterai (%): ");
        int baterai = sc.nextInt();

        System.out.print("Masukkan penggunaan RAM (GB): ");
        double ram = sc.nextDouble();

        System.out.print("Masukkan kapasitas penyimpanan terpakai (%): ");
        int storage = sc.nextInt();

        if (suhu > 80) {
            System.out.println("⚠️ Suhu CPU terlalu tinggi!");
        } else {
            System.out.println("✅ Suhu CPU normal.");
        }

        if (baterai < 20) {
            System.out.println("⚠️ Baterai lemah!");
        } else {
            System.out.println("✅ Baterai baik.");
        }

        if (ram > 8) {
            System.out.println("⚠️ Penggunaan RAM tinggi!");
        } else {
            System.out.println("✅ Penggunaan RAM normal.");
        }

        if (storage > 90) {
            System.out.println("⚠️ Penyimpanan hampir penuh!");
        } else {
            System.out.println("✅ Penyimpanan cukup.");
        }

        System.out.println("=== Pemeriksaan selesai ===");
        sc.close();
    }
}
