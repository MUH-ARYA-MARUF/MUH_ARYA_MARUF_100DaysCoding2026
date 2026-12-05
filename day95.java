import java.util.Scanner;

public class day95 {
    static int penjumlahan(int a, int b){
        return a + b;
    }
    static int pengurangan(int a, int b){
        return a - b;
    }
    static int perkalian(int a, int b){
        return a * b;
    }
    static int pembagian(int a, int b){
        return a / b;
    }
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Masukkan angka pertama : ");
        int a = ab.nextInt();
        System.out.print("Masukkan angka kedua : ");
        int b = ab.nextInt();

        System.out.println("Penjumlahan: "+ penjumlahan(a, b));
        System.out.println("Pengurangan: "+pengurangan(a,b));
        System.out.println("Perkalian: "+perkalian(a,b));

        if (b != 0){
            System.out.println("Pembagian: "+pembagian(a,b));
        }else{
            System.out.println("Tidak bisa dibagi dengan nol");
        }
    }
}
