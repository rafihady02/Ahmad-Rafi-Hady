
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int angka1 = -1;
        int angka2 = -1;
        double pengali = -1;
        double toleransi = -1;

        System.out.println("=== PROGRAM HITUNG RESISTOR ===");

        System.out.print("Warna gelang pertama: ");
        String warna1 = input.nextLine().toLowerCase();

        System.out.print("Warna gelang kedua: ");
        String warna2 = input.nextLine().toLowerCase();

        System.out.print("Warna gelang ketiga: ");
        String warna3 = input.nextLine().toLowerCase();

        System.out.print("Warna gelang keempat: ");
        String warna4 = input.nextLine().toLowerCase();

        // Gelang pertama
        if (warna1.equals("hitam")) angka1 = 0;
        else if (warna1.equals("cokelat")) angka1 = 1;
        else if (warna1.equals("merah")) angka1 = 2;
        else if (warna1.equals("oranye")) angka1 = 3;
        else if (warna1.equals("kuning")) angka1 = 4;
        else if (warna1.equals("hijau")) angka1 = 5;
        else if (warna1.equals("biru")) angka1 = 6;
        else if (warna1.equals("ungu")) angka1 = 7;
        else if (warna1.equals("abu-abu")) angka1 = 8;
        else if (warna1.equals("putih")) angka1 = 9;

        // Gelang kedua
        if (warna2.equals("hitam")) angka2 = 0;
        else if (warna2.equals("cokelat")) angka2 = 1;
        else if (warna2.equals("merah")) angka2 = 2;
        else if (warna2.equals("oranye")) angka2 = 3;
        else if (warna2.equals("kuning")) angka2 = 4;
        else if (warna2.equals("hijau")) angka2 = 5;
        else if (warna2.equals("biru")) angka2 = 6;
        else if (warna2.equals("ungu")) angka2 = 7;
        else if (warna2.equals("abu-abu")) angka2 = 8;
        else if (warna2.equals("putih")) angka2 = 9;

        // Gelang ketiga (pengali)
        if (warna3.equals("hitam")) pengali = 1;
        else if (warna3.equals("cokelat")) pengali = 10;
        else if (warna3.equals("merah")) pengali = 100;
        else if (warna3.equals("oranye")) pengali = 1000;
        else if (warna3.equals("kuning")) pengali = 10000;
        else if (warna3.equals("hijau")) pengali = 100000;
        else if (warna3.equals("biru")) pengali = 1000000;
        else if (warna3.equals("emas")) pengali = 0.1;
        else if (warna3.equals("perak")) pengali = 0.01;

        // Gelang keempat (toleransi)
        if (warna4.equals("cokelat")) toleransi = 1;
        else if (warna4.equals("merah")) toleransi = 2;
        else if (warna4.equals("hijau")) toleransi = 0.5;
        else if (warna4.equals("biru")) toleransi = 0.25;
        else if (warna4.equals("ungu")) toleransi = 0.1;
        else if (warna4.equals("abu-abu")) toleransi = 0.05;
        else if (warna4.equals("emas")) toleransi = 5;
        else if (warna4.equals("perak")) toleransi = 10;

        // Pemeriksaan dan perhitungan
        if (angka1 >= 0 && angka2 >= 0
                && pengali >= 0 && toleransi >= 0) {

            double hambatan = (angka1 * 10 + angka2) * pengali;
            double batas = hambatan * toleransi / 100;

            System.out.println("\n=== HASIL PERHITUNGAN ===");
            System.out.println("Hambatan: " + hambatan + " Ohm");
            System.out.println("Toleransi: " + toleransi + "%");
            System.out.println("Nilai minimum: " + (hambatan - batas) + " Ohm");
            System.out.println("Nilai maksimum: " + (hambatan + batas) + " Ohm");

        } else {
            System.out.println("Warna gelang tidak valid!");
        }

        input.close();
    }
}
