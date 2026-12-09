public class day99 {
    static boolean prima(int n) {
        if (n < 2){
            return false;
        }
         for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int n = 20;
        System.out.println("Bilanngan prima dari 1 sampai "+n+ ":");

        for (int i = 1; i <= n; i++){
            if (prima(i)){
                System.out.println(i+ " ");
            }
        }
    }
}
