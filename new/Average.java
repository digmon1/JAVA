import java.util.Scanner;

class Average {
    public static double calculateAverage(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input the first number: ");
        int a = sc.nextInt();

        System.out.print("Input the second number: ");
        int b = sc.nextInt();

        System.out.print("Input the third number: ");
        int c = sc.nextInt();

        System.out.println("Average: " + calculateAverage(a, b, c));

        sc.close();
    }
}