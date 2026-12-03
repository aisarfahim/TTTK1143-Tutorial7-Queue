
import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class StackQueue {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of test cases: ");
        int T = Integer.parseInt(input.nextLine());

        for (int t = 0; t < T; t++) {

            String line = input.nextLine();

            Stack<Character> stack =
                new Stack<Character>();

            Queue<Character> queue =
                new LinkedList<Character>();

            // Process each character
            for (int i = 0; i < line.length(); i++) {

                char ch = line.charAt(i);

                // If character is a letter, push into stack
                if (Character.isLetter(ch)) {

                    stack.push(ch);
                }

                // If character is an asterisk
                else if (ch == '*') {

                    if (!stack.isEmpty()) {

                        char removed = stack.pop();

                        queue.add(removed);
                    }
                }
            }

            // Display Stack contents (Top to Bottom)
            System.out.print("[ ");

            for (int i = stack.size() - 1; i >= 0; i--) {

                System.out.print(stack.get(i) + " ");
            }

            System.out.print("] ");

            // Display Queue contents
            System.out.print("[ ");

            while (!queue.isEmpty()) {

                System.out.print(queue.remove() + " ");
            }

            System.out.println("]");
        }

        input.close();
    }
}
