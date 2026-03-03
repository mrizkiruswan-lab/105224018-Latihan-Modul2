import java.util.Scanner;

public class LatihanModul2 {
    public static void main(String[] args) throws Exception {
        String nama = "Ruswan";
        int sks = 2;
        double ipk = 1.25;
        boolean isLulus = false;
        
        System.out.print("Nama : " + nama);
        System.out.println("SKS :" + sks + "dengan IPK : " + ipk);
        System.out.println("apakah saya lulus :" + isLulus);

        int a = 20, b = 10;
        int c = 10, d = 3;
        double hasil = c/d;

        System.out.println("hasil perkalian 20 dan 10 :" + (a*b));
        System.out.println("hasil perjumlahan 20 dan 10 : " + (a+b));
        System.out.println("hasil pembagian 10/3 : " + ((double)c/d)); 
        System.out.println("hasil pembagian 10/3 : " + hasil);
        System.out.println("modulus = " + (c%d));

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Tanggal Lahir :");
        int tanggalLahir = input.nextInt();

        input.nextLine();

        System.out.print("Masukkan Nama Lengkap :");
        String namaLengkap = input.nextLine();

        System.out.println(nama + " " + tanggalLahir);
        input.close();


    }
}
