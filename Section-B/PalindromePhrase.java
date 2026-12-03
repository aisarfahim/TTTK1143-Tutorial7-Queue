
import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class PalindromePhrase {

    public static boolean isPalindrome(String phrase) {

        Stack<Character> stack =
            new Stack<Character>();

        Queue<Character> queue =
            new LinkedList<Character>();

        // Process each character
        for (int i = 0; i < phrase.length(); i++) {

            char ch = phrase.charAt(i);

            // Ignore spaces and punctuation
            if (Character.isLetterOrDigit(ch)) {

                ch = Character.toLowerCase(ch);

                // Add character to Stack and Queue
                stack.push(ch);
                queue.add(ch);
            }
        }

        // Compare Stack and Queue
        while (!stack.isEmpty()) {

            char stackChar = stack.pop().charValue();

            char queueChar = queue.remove().charValue();

            if (stackChar != queueChar) {

                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of test cases: ");

        int T = Integer.parseInt(input.nextLine());

        for (int i = 0; i < T; i++) {

            String phrase = input.nextLine();

            if (isPalindrome(phrase)) {

                System.out.println("Yes");

            } else {

                System.out.println("No");
            }
        }

        input.close();
    }
}
