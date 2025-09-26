import java.util.Scanner;

public class Input {
    private final Scanner scanner;
    public Input() {
        scanner = new Scanner(System.in);
    }
    public int getNumber(int min, int max, String message) {
        System.out.print(message);
        int n;
        while (true) {
            if(scanner.hasNextInt()) {
                n = scanner.nextInt();
                if(n <= max && n >= min)
                    break;
                else
                    System.out.printf("Please put a number between %d and %d!", min, max);
            } else {
                scanner.next();
                System.out.println("Must be a valid whole number!");
            }
        }
        return n;
    }
    public boolean getContinue() {
        System.out.print("Continue? y/N: ");
        char value = scanner.next().toLowerCase().charAt(0);
        return value == 'y';
    }
    public void close() { scanner.close(); }
}
