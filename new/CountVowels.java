import java.util.Scanner;

class CountVowels {
    public static int countVowels(String str) {
        int count = 0;

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input the string: ");
        String str = sc.nextLine();

        System.out.println("Number of vowels: " + countVowels(str));

        sc.close();
    }
}