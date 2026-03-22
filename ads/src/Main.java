import java.util.Scanner;

public class Main {

    // Task 1: Print Digits of a Number [cite: 24, 25]
    public static void printDigits(int n) {
        if (n < 10) {
            System.out.println(n);
            return;
        }
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    // Task 2: Average of Elements [cite: 34, 35]
    public static double sumArray(int[] arr, int index) {
        if (index == arr.length) return 0;
        return arr[index] + sumArray(arr, index + 1);
    }

    public static double getAverage(int[] arr) {
        if (arr.length == 0) return 0;
        return sumArray(arr, 0) / arr.length;
    }

    // Task 3: Prime Number Check [cite: 41, 42]
    // Helper method to keep track of the divisor

    private static boolean isPrimeHelper(int n, int divisor) {
        if (n <= 1) return false;
        if (divisor == 1) return true;
        if (n % divisor == 0) return false;
        return isPrimeHelper(n, divisor - 1);
    }

    public static String checkPrime(int n) {
        if (isPrimeHelper(n, n / 2)) {
            return "Prime"; // [cite: 47]
        } else {
            return "Composite"; // [cite: 48]
        }
    }

    // Task 4: Factorial [cite: 49, 50]
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    // Task 5: Fibonacci Number [cite: 54, 55]
    public static int fibonacci(int n) {
        if (n == 0) return 0; // [cite: 61]
        if (n == 1) return 1; // [cite: 61]
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Task 6: Power Function [cite: 59, 62]
    public static int power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    // Task 7: Reverse Output [cite: 66, 67]
    public static void printReverse(Scanner sc, int n) {
        if (n == 0) return;
        int num = sc.nextInt();
        printReverse(sc, n - 1);
        System.out.print(num + " ");
    }

    // Task 8: Check Digits in String [cite: 73, 74]
    private static boolean checkDigitsHelper(String s, int index) {
        if (index == s.length()) return true;
        if (!Character.isDigit(s.charAt(index))) return false;
        return checkDigitsHelper(s, index + 1);
    }

    public static String checkDigits(String s) {
        if (checkDigitsHelper(s, 0)) {
            return "Yes"; // [cite: 75]
        } else {
            return "No"; // [cite: 75]
        }
    }

    // Task 9: Count Characters in a String [cite: 78, 80]
    public static int countCharacters(String s) {
        if (s.isEmpty()) return 0;
        return 1 + countCharacters(s.substring(1));
    }

    // Task 10: Greatest Common Divisor (GCD) [cite: 87, 88]
    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== ADS ASSIGNMENT 1: ALL TASKS ===");

        // Task 1: Digits
        System.out.print("\nTask 1 (Print Digits). Enter number: ");
        printDigits(sc.nextInt());

        // Task 2: AVG
        System.out.print("\nTask 2 (Average). Enter array size: ");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        System.out.println("Enter " + n2 + " elements:");
        for(int i=0; i<n2; i++) arr2[i] = sc.nextInt();
        System.out.println("Average: " + getAverage(arr2));

        // Task 3: Prime: part-1
        System.out.print("\nTask 3 (Prime). Enter number: ");
        System.out.println("Result: " + checkPrime(sc.nextInt()));

        // Task 3: Prime: part-2
        System.out.print("\nTask 3 (Prime). Enter number: ");
        System.out.println("Result: " + checkPrime(sc.nextInt()));

        // Task 4: Factorial
        System.out.print("\nTask 4 (Factorial). Enter n: ");
        System.out.println("Result: " + factorial(sc.nextInt()));

        // Task 5: Fibonacci
        System.out.print("\nTask 5 (Fibonacci). Enter n: ");
        System.out.println("Result: " + fibonacci(sc.nextInt()));

        // Task 5: Fibonacci
        System.out.print("\nTask 5 (Fibonacci). Enter n: ");
        System.out.println("Result: " + fibonacci(sc.nextInt()));

        // Task 6: Power
        System.out.print("\nTask 6 (Power). Enter base a and power n: ");
        System.out.println("Result: " + power(sc.nextInt(), sc.nextInt()));

        // Task 7: Reverse Output
        System.out.print("\nTask 7 (Reverse). Enter number of elements: ");
        int n7 = sc.nextInt();
        System.out.println("Enter " + n7 + " elements:");
        printReverse(sc, n7);
        System.out.println();


        // Task 8: Check Digits in String
        System.out.print("\nTask 8 (All Digits?). Enter string: ");
        sc.nextLine(); // очистка буфера
        System.out.println("Result: " + checkDigits(sc.nextLine()));

        // Task 8: Check Digits in String
        System.out.print("\nTask 8 (All Digits?). Enter string: ");
        sc.nextLine(); // очистка буфера
        System.out.println("Result: " + checkDigits(sc.nextLine()));

        // Task 9: Count Characters
        System.out.print("\nTask 9 (String Length). Enter string: ");
        System.out.println("Length: " + countCharacters(sc.nextLine()));

        // Task 9: Count Characters
        System.out.print("\nTask 9 (String Length). Enter string: ");
        System.out.println("Length: " + countCharacters(sc.nextLine()));

        // Task 10: GCD
        System.out.print("\nTask 10 (GCD). Enter two numbers: ");
        System.out.println("GCD: " + gcd(sc.nextInt(), sc.nextInt()));

        // Task 10: GCD
        System.out.print("\nTask 10 (GCD). Enter two numbers: ");
        System.out.println("GCD: " + gcd(sc.nextInt(), sc.nextInt()));

        System.out.println("\n=== ALL TASKS COMPLETED ===" +
                ".\n" +
                "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⡠⠤⠶⠖⠒⠓⠒⠒⠦⣤⣀\n" +
                "⠄⠄⠄⠄⠄⢠⢴⡶⣢⡽⠿⠯⢶⢄⠄⠄⠄⠄⠄⠄⠄⠉⠙⠦⣄\n" +
                "⠄⠄⠄⠄⣠⣚⠭⠚⣁⠴⠒⠛⠛⣻⣒⡄⠄⠄⠄⠄⠄⠄⠄⠄⠈⢳⣶⡶⠶⣤⣤⣄⣀⡀\n" +
                "⢀⣴⣚⡽⢋⡴⠒⠋⢁⡴⠒⠉⠉⠉⠁⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠐⣶⠄⠄⠈⠄⠄⠉⠙⢷⣄\n" +
                "⠏⠄⡜⠁⠈⢡⠞⠁⠉⠑⠒⠒⠒⠒⠺⢖⡆⠄⠄⠄⠄⠄⠄⠄⣀⣷⣿⠄⠄⠄⠄⠄⠄⠄⢨⡿\n" +
                "⢀⡎⠄⠄⠄⠄⠄⣠⣶⣾⣯⣭⣭⣉⠉⣡⠄⠄⣤⣀⣤⣤⣶⣿⣿⣿⠇⠄⠄⠄⠄⠄⠄⢀⡾⠁\n" +
                "⠋⠄⠄⠄⠄⠄⣴⣿⡿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠋⠄⠄⠄⠄⠄⢢⣤⠶⠋\n" +
                "⠄⠄⠄⠄⠄⣸⠟⠁⠄⠄⠈⠛⠛⠛⠛⠛⠛⠛⠛⠛⠉⠁⠄⠄⠄⠄⣀⣠⣴⡖⠋⠁\n" +
                "⠄⠄⡠⠔⠋⣱⣦⣀⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣶⣿⣿⣿⣿⣆\n" +
                "⢀⠟⠄⠄⢀⣿⣿⣿⣷⣶⣶⣤⣀⣠⣠⣀⣀⣠⣤⠤⣴⡿⢉⣿⣿⣿⣿⣿⡻⣷⠙⠂\n" +
                "⠄⠄⠄⠄⠘⡇⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠛⢿⣗⠒⣞⣭⠆⣿⢏⣼⣯⠙⠃\n" +
                "⠄⠄⠄⠄⠄⠄⠈⠈⠻⣿⡷⠄⠄⠄⠈⣿⡆⠄⠄⠄⠈⠁⠁⣰⡷⢿\n" +
                "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⢳⣄⠄⠄⣀⣙⣁⣀⣀⣀⠄⢀⠔⠉⠃\n" +
                "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠈⢹⢱⣤⡀⠐⠲⠶⠄⢀⣤⣾\n" +
                "⠄⠄⠄⠄⠄⠄⠄⣀⣀⡀⠄⣸⠄⢻⣿⣷⣶⣤⣶⣿⠟⢿⠄⠄⣀⣀⣀⣀⣀\n" +
                "⠄⠄⠄⠄⢀⡞⠋⠉⠉⢉⣉⡟⢀⠄⢻⣿⣿⣿⣿⣿⠄⠘⢿⡋⠉⠉⠉⠉⠉⠻⣆\n" +
                "⠄⠄⠄⠄⠚⠁⠄⡶⠿⢿⠋⠄⠘⣇⠈⣿⡿⠃⣾⡇⡠⠄⠄⠙⣿⣿⣷⣦⡀⠄⠈⠃\n" +
                "⠄⠄⠄⠄⠄⠄⢸⣁⣀⣨⣷⣀⠄⣿⡄⠘⣧⠄⠟⣸⠃⣠⣤⣤⣧⣤⣤⣭⣿⠄⠄⠄\n" +
                "⠄⠄⠄⠄⠄⠄⢸⠄⠄⠄⠈⠛⠈⠙⢷⠄⠘⣆⣴⡟⠚⠁⢠⡏⠄⠄⠄⠄⢸⡇⠄⠄\n" +
                "⠄⠄⠄⠄⠄⠄⠸⠄⠄⠄⠄⠄⠄⠄⠄⠁⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠸⠁⠄⠄\n" );
        sc.close();
    }
}
