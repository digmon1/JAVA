import java.util.Scanner;

class MiddleCharacter {
    public static String findMiddle(String str) {
        int position = str.length() / 2;

        if (str.length() % 2 == 0) {
            return str.substring(position - 1, position + 1);
        } else {
            return str.substring(position, position + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input a string: ");
        String str = sc.nextLine();

        System.out.println("Middle character(s): " + findMiddle(str));

        sc.close();
    }
}