
import java.util.Scanner;

public class AIChatbot {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       WELCOME TO JAVA AI CHATBOT");
        System.out.println("======================================");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("\nHello " + name + "! Welcome!");
        System.out.println("I am your Java chatbot.");
        System.out.println("Type 'help' to see what I can do.");
        System.out.println("Type 'bye' to exit.");

        while (true) {

            System.out.print("\n" + name + ": ");
            String input = sc.nextLine().toLowerCase().trim();

            String response = getResponse(input);

            System.out.println("Chatbot: " + response);

            if (input.equals("bye") || input.equals("exit")) {
                break;
            }
        }

        System.out.println("\nThank you for chatting!");
        sc.close();
    }

    static String getResponse(String input) {

        if (input.contains("hello") ||
            input.contains("hi") ||
            input.contains("hey")) {

            return "Hello! How can I help you today?";
        }

        else if (input.contains("how are you")) {

            return "I am doing great! How can I assist you?";
        }

        else if (input.contains("your name")) {

            return "I am Java AI Chatbot, your virtual assistant.";
        }

        else if (input.contains("java")) {

            return "Java is an object-oriented programming language.";
        }

        else if (input.contains("python")) {

            return "Python is a popular, beginner-friendly programming language.";
        }

        else if (input.contains("college")) {

            return "College is a great place to learn and develop new skills!";
        }

        else if (input.contains("help")) {

            return "You can ask about Java, Python, college, or general greetings.";
        }

        else if (input.contains("thank")) {

            return "You're welcome! Happy to help.";
        }

        else if (input.contains("bye") ||
                 input.contains("exit")) {

            return "Goodbye! Have a wonderful day!";
        }

        else {

            return "Sorry, I don't understand that yet. Type 'help' for suggestions.";
        }
    }
}
