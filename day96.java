import java.util.Scanner;

public class day96 {
    static int LuasPersegi(int sisi){
        return sisi * sisi;
    }
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Masukkan sisi : ");
        int sisi = ab.nextInt();

        int hasil = LuasPersegi(sisi);
        System.out.println("Hasilnya : "+hasil);
        ab.close();
    }
}
