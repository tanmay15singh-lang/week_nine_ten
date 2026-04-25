import java.util.Scanner;

public class Level2_StringLength {

    public static int findLength(String str) {
        int count = 0;

        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {
            // stop when exception occurs
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.next();

        int manual = findLength(text);
        int builtin = text.length();

        System.out.println("Manual Length: " + manual);
        System.out.println("Built-in Length: " + builtin);
    }
}