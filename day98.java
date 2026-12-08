import java.util.Scanner;

public class day98 {
    static int fibonacci(int n) {
        if (n == 1 || n == 2) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.print("Masukkan jumlah deret: ");
        int n = ab.nextInt();
      
        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        ab.close();
    }
}
