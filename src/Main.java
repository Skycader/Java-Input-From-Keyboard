import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("> Hello, what's your name?");
        System.out.print("> ");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine().trim();
        System.out.println("> Greetings, Mr. " + name + "!");
    }
}