import java.util.Scanner;

public class Palindrome {
    public static String isPalindrome(String s) {

        if (s.length() <= 1) {
            return "YES";
        }

        if (s.charAt(0) != s.charAt(s.length() - 1)) {
            return "NO";
        }

        return isPalindrome(s.substring(1, s.length() - 1));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите слово для проверки на палиндром: ");
        String word = scanner.nextLine().toLowerCase();

        System.out.println(isPalindrome(word));

        scanner.close();
    }
}