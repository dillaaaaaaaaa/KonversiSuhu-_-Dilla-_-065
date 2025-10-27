/**
 * Program Konversi Suhu Sederhana
 *
 * <p>Program ini memungkinkan pengguna untuk mengonversi suhu antara satuan Celsius,
 * Fahrenheit, dan Kelvin menggunakan menu interaktif berbasis console.</p>
 *
 * <p>Disusun untuk pembelajaran dasar pemrograman Java: penggunaan class, method statis,
 * enkapsulasi (getter dan setter), serta pemrosesan input dengan Scanner.</p>
 *
 * @author Dilla
 * @version 1.0
 * @since 2025-10-27
 */

import java.util.Scanner;

/**
 * Kelas Suhu digunakan untuk menyimpan nilai suhu yang akan dikonversi.
 * <p>Menerapkan konsep enkapsulasi dengan atribut private dan akses melalui
 * getter dan setter.</p>
 */
class Suhu {
    /** Menyimpan nilai suhu yang dimasukkan pengguna. */
    private double nilai;

    /**
     * Mengambil nilai suhu.
     * @return nilai suhu saat ini.
     */
    public double getNilai() {
        return nilai;
    }

    /**
     * Mengatur nilai suhu.
     * @param nilai nilai suhu yang ingin diset.
     */
    public void setNilai(double nilai) {
        this.nilai = nilai;
    }
}

/**
 * Kelas KonversiUtil berisi method utilitas untuk melakukan berbagai
 * konversi suhu antar satuan (Celsius, Fahrenheit, dan Kelvin).
 * <p>Semua method bersifat statis sehingga dapat dipanggil tanpa membuat objek.</p>
 */
class KonversiUtil {

    /** Konstanta untuk offset suhu antara Celsius dan Kelvin. */
    public static final double KELVIN_OFFSET = 273.15;

    /**
     * Mengonversi suhu dari Celsius ke Fahrenheit.
     * Rumus: F = (C × 9/5) + 32
     *
     * @param c suhu dalam derajat Celsius.
     * @return suhu dalam derajat Fahrenheit.
     */
    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    /**
     * Mengonversi suhu dari Celsius ke Kelvin.
     * Rumus: K = C + 273.15
     *
     * @param c suhu dalam derajat Celsius.
     * @return suhu dalam Kelvin.
     */
    public static double celsiusToKelvin(double c) {
        return c + KELVIN_OFFSET;
    }

    /**
     * Mengonversi suhu dari Fahrenheit ke Celsius.
     * Rumus: C = (F - 32) × 5/9
     *
     * @param f suhu dalam derajat Fahrenheit.
     * @return suhu dalam derajat Celsius.
     */
    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    /**
     * Mengonversi suhu dari Kelvin ke Celsius.
     * Rumus: C = K - 273.15
     *
     * @param k suhu dalam Kelvin.
     * @return suhu dalam derajat Celsius.
     */
    public static double kelvinToCelsius(double k) {
        return k - KELVIN_OFFSET;
    }
}

/**
 * Kelas utama untuk menjalankan program konversi suhu.
 * <p>Menampilkan menu, menerima input pengguna, dan menampilkan hasil konversi.</p>
 */
public class KonversiSuhuApp {
    /**
     * Metode utama (main) untuk menjalankan program.
     *
     * @param args argumen baris perintah (tidak digunakan dalam program ini).
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Suhu suhuObj = new Suhu();

        int pilihan = input(input, suhuObj);

        double hasil;
        String dari = "", ke = "";

        switch (pilihan) {
            case 1:
                hasil = KonversiUtil.celsiusToFahrenheit(suhuObj.getNilai());
                dari = "Celsius";
                ke = "Fahrenheit";
                break;
            case 2:
                hasil = KonversiUtil.celsiusToKelvin(suhuObj.getNilai());
                dari = "Celsius";
                ke = "Kelvin";
                break;
            case 3:
                hasil = KonversiUtil.fahrenheitToCelsius(suhuObj.getNilai());
                dari = "Fahrenheit";
                ke = "Celsius";
                break;
            case 4:
                hasil = KonversiUtil.kelvinToCelsius(suhuObj.getNilai());
                dari = "Kelvin";
                ke = "Celsius";
                break;
            default:
                System.out.println("Pilihan tidak valid.");
                input.close();
                return;
        }

        tampilkanHasil(suhuObj.getNilai(), dari, hasil, ke);
        input.close();
    }

    private static int input(Scanner input, Suhu suhuObj) {
        System.out.println("=== Program Konversi Suhu Sederhana ===");
        System.out.println("1. Celsius ke Fahrenheit");
        System.out.println("2. Celsius ke Kelvin");
        System.out.println("3. Fahrenheit ke Celsius");
        System.out.println("4. Kelvin ke Celsius");
        System.out.print("Pilih (1-4): ");
        int pilihan = input.nextInt();

        System.out.print("Masukkan nilai suhu: ");
        suhuObj.setNilai(input.nextDouble());
        return pilihan;
    }

    /**
     * Menampilkan hasil konversi suhu dengan format yang rapi.
     *
     * @param nilaiAwal nilai suhu sebelum konversi.
     * @param dari satuan asal suhu (misal: Celsius, Fahrenheit, Kelvin).
     * @param hasil nilai suhu hasil konversi.
     * @param ke satuan tujuan suhu.
     */
    private static void tampilkanHasil(double nilaiAwal, String dari, double hasil, String ke) {
        System.out.printf("\nHasil konversi: %.2f° %s = %.2f° %s\n", nilaiAwal, dari, hasil, ke);
    }
}
