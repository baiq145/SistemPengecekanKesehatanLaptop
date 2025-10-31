package AfterRefactoring;

import java.util.Scanner;


public class SistemPengecekanKesehatanLaptop {
    /** Suhu CPU dalam derajat Celsius. */
    private double suhuCPU;
    /** Persentase kapasitas baterai (0–100%). */
    private int baterai;
    /** Penggunaan RAM dalam gigabyte. */
    private double ram;
    /** Persentase kapasitas penyimpanan yang terpakai (0–100%). */
    private int storage;
    /**
     * Konstruktor untuk menginisialisasi data kesehatan laptop.
     *
     * @param suhuCPU Suhu CPU dalam derajat Celsius.
     * @param baterai Kapasitas baterai dalam persen.
     * @param ram Penggunaan RAM dalam GB.
     * @param storage Persentase kapasitas penyimpanan terpakai.
     */

    // Encapsulate Field + Constructor
    public SistemPengecekanKesehatanLaptop(double suhuCPU, int baterai, double ram, int storage) {
        /** Suhu CPU dalam derajat Celsius. */
        this.suhuCPU = suhuCPU;
        this.baterai = baterai;
        this.ram = ram;
        this.storage = storage;
    }

    public void checkCpu() {
        System.out.println(suhuCPU > 80 ? "⚠️ Suhu CPU terlalu tinggi!" : "✅ Suhu CPU normal.");
    }

    public void checkBattery() {
        System.out.println(baterai < 20 ? "⚠️ Baterai lemah!" : "✅ Baterai baik.");
    }

    public void checkRam() {
        System.out.println(ram > 8 ? "⚠️ Penggunaan RAM tinggi!" : "✅ Penggunaan RAM normal.");
    }

    public void checkStorage() {
        System.out.println(storage > 90 ? "⚠️ Penyimpanan hampir penuh!" : "✅ Penyimpanan cukup.");
    }
    public void showHealthReport() {
        System.out.println("\n=== Hasil Pemeriksaan Kesehatan Laptop ===");
        checkCpu();
        checkBattery();
        checkRam();
        checkStorage();
        System.out.println("=== Pemeriksaan selesai ===");
    }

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

        SistemPengecekanKesehatanLaptop laptop =
                new SistemPengecekanKesehatanLaptop(suhu, baterai, ram, storage);

        laptop.showHealthReport();
        sc.close();
    }
}
