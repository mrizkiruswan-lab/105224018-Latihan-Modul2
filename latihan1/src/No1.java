import java.util.Scanner;

public class No1 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Panjang : ");
        Double panjang = input.nextDouble();

        System.out.print("Masukkan Lebar : ");
        Double lebar = input.nextDouble();

        System.out.print("Masukkan Tinggi : ");
        Double tinggi = input.nextDouble();

        double luasDinding = 2 * (panjang * tinggi) + 2 * (lebar * tinggi);

        double kebutuhanCat = Math.ceil(luasDinding / 10);

        System.out.println("Luas dinding = " + luasDinding + " m2");
        System.out.println("Cat yang dibutuhkan = " + kebutuhanCat + " liter");

        input.close();

    }
}
