import java.util.Scanner;

public class AIChatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String message;

        System.out.println("================================");
        System.out.println("       JAVA AI CHATBOT");
        System.out.println("================================");
        System.out.println("Hello! I am your Java Chatbot.");
        System.out.println("Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou: ");
            message = sc.nextLine().toLowerCase().trim();

            if (message.equals("bye")) {

                System.out.println("Bot: Goodbye! Have a nice day.");
                break;

            } else if (message.contains("hello")
                    || message.contains("hi")) {

                System.out.println("Bot: Hello! How can I help you?");

            } else if (message.contains("your name")) {

                System.out.println("Bot: My name is Java Chatbot.");

            } else if (message.contains("how are you")) {

                System.out.println("Bot: I am fine. Thank you!");

            } else if (message.contains("java")) {

                System.out.println("Bot: Java is an object-oriented programming language.");

            } else if (message.contains("programming")) {

                System.out.println("Bot: Programming means giving instructions to a computer.");

            } else if (message.contains("your creator")) {

                System.out.println("Bot: I was created as a Java programming project.");

            } else if (message.contains("thank")) {

                System.out.println("Bot: You are welcome!");

            } else if (message.contains("help")) {

                System.out.println("Bot: I can answer basic questions about Java and programming.");

            } else if (message.contains("what can you do")) {

                System.out.println("Bot: I can chat and answer some basic questions.");

            } else {

                System.out.println("Bot: Sorry, I don't understand that question.");
            }
        }

        sc.close();
    }
}