import java.util.Scanner;

public class No4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total detik: ");
        int totalDetik = input.nextInt();

        int jam = totalDetik / 3600;
        int sisa = totalDetik % 3600;

        int menit = sisa / 60;
        int detik = sisa % 60;

        System.out.println("Hasil konversi: " + jam + " Jam, " + menit + " Menit, " + detik + " Detik");

        input.close();
    }
}