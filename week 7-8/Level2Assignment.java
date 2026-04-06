import java.util.Scanner;

public class Level2Assignment {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        leapYear(sc);
        recursiveSum(sc);
        unitConvert();
        studentVote(sc);
        smallestLargest(sc);

        sc.close();
    }

    // 1️⃣ Leap Year
    static void leapYear(Scanner sc) {
        System.out.print("Enter year: ");
        int y = sc.nextInt();

        boolean leap = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);

        System.out.println(leap ? "Leap Year" : "Not Leap Year");
    }

    // 2️⃣ Recursive Sum
    static void recursiveSum(Scanner sc) {
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.println("Sum = " + rec(n));
    }

    static int rec(int n) {
        if (n == 1) return 1;
        return n + rec(n - 1);
    }

    // 3️⃣ Unit Convertor
    static void unitConvert() {
        double km = 10;
        System.out.println("KM to Miles = " + (km * 0.621371));
    }

    // 4️⃣ Student Vote
    static void studentVote(Scanner sc) {
        int[] ages = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter age: ");
            ages[i] = sc.nextInt();

            System.out.println(ages[i] >= 18 ? "Can Vote" : "Cannot Vote");
        }
    }

    // 5️⃣ Smallest & Largest
    static void smallestLargest(Scanner sc) {
        System.out.print("Enter 3 numbers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();

        int min = Math.min(a, Math.min(b, c));
        int max = Math.max(a, Math.max(b, c));

        System.out.println("Min = " + min + ", Max = " + max);
    }
}