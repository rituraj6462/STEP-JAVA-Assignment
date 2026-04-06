import java.util.Scanner;

public class Level3Assignment {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        prime(sc);
        buzz(sc);
        perfect(sc);
        otp();
        palindrome(sc);

        sc.close();
    }

    // 1️⃣ Prime
    static void prime(Scanner sc) {
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        boolean prime = true;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                prime = false;
                break;
            }
        }

        System.out.println(prime ? "Prime" : "Not Prime");
    }

    // 2️⃣ Buzz Number
    static void buzz(Scanner sc) {
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.println((n % 7 == 0 || n % 10 == 7) ? "Buzz" : "Not Buzz");
    }

    // 3️⃣ Perfect Number
    static void perfect(Scanner sc) {
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        int sum = 0;

        for (int i = 1; i < n; i++) {
            if (n % i == 0) sum += i;
        }

        System.out.println(sum == n ? "Perfect" : "Not Perfect");
    }

    // 4️⃣ OTP Generator
    static void otp() {
        int otp = (int)(Math.random() * 900000) + 100000;
        System.out.println("OTP = " + otp);
    }

    // 5️⃣ Palindrome
    static void palindrome(Scanner sc) {
        System.out.print("Enter number: ");
        int n = sc.nextInt(), rev = 0, temp = n;

        while (n != 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }

        System.out.println(temp == rev ? "Palindrome" : "Not Palindrome");
    }
}