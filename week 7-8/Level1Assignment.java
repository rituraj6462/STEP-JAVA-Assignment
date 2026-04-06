import java.util.Scanner;

public class Level1Assignment {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        simpleInterest(sc);
        handshakes(sc);
        triangleRun(sc);
        numberType(sc);
        springSeason(sc);
        naturalSum(sc);

        sc.close();
    }

    // 1️⃣ Simple Interest
    static void simpleInterest(Scanner sc) {
        System.out.print("Enter P, R, T: ");
        double p = sc.nextDouble(), r = sc.nextDouble(), t = sc.nextDouble();

        double si = calculateSI(p, r, t);
        System.out.println("Simple Interest = " + si);
    }

    static double calculateSI(double p, double r, double t) {
        return (p * r * t) / 100;
    }

    // 2️⃣ Handshakes
    static void handshakes(Scanner sc) {
        System.out.print("Enter students: ");
        int n = sc.nextInt();

        System.out.println("Handshakes = " + (n * (n - 1)) / 2);
    }

    // 3️⃣ Triangle rounds
    static void triangleRun(Scanner sc) {
        System.out.print("Enter 3 sides: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();

        double perimeter = a + b + c;
        double rounds = 5000 / perimeter;

        System.out.println("Rounds = " + rounds);
    }

    // 4️⃣ Number type
    static void numberType(Scanner sc) {
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.println(checkNumber(n));
    }

    static int checkNumber(int n) {
        if (n > 0) return 1;
        else if (n < 0) return -1;
        else return 0;
    }

    // 5️⃣ Spring Season
    static void springSeason(Scanner sc) {
        System.out.print("Enter month & day: ");
        int m = sc.nextInt(), d = sc.nextInt();

        boolean isSpring = (m == 3 && d >= 20) || (m > 3 && m < 6) || (m == 6 && d <= 20);

        System.out.println(isSpring ? "Spring Season" : "Not Spring");
    }

    // 6️⃣ Sum of natural numbers
    static void naturalSum(Scanner sc) {
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) sum += i;

        System.out.println("Sum = " + sum);
    }
}