import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static char[][] grid = new char[3][3];
    private static char player = 'X';
    public static void main(String[] args) {
        while (!hasWon() && !isDraw()) {
            printTable();
            System.out.println(player + "'s turn!");
            while(true) {
                int xPos = getNumber(1, 3, "Enter X position: ");
                int yPos = getNumber(1, 3, "Enter Y position: ");
                if(!Character.isAlphabetic(grid[xPos-1][yPos-1])) {
                    grid[xPos-1][yPos-1] = player;
                    player = player == 'X' ? 'Y' : 'X';
                    break;
                } else System.out.println("Already taken!");
            }
        }
        if(hasWon()) {
            // winner
            char winner = player == 'X' ? 'Y' : 'X';
            System.out.println(winner + " has won!");
        } else {
            // draw
            System.out.println("Nobody won :(");
        }
    }
    public static boolean isDraw() {
        for(int x = 0; x < 3; x++) {
            for(int y = 0; y < 3; y++) {
                if(!Character.isAlphabetic(grid[x][y]))
                    return false;
            }
        }
        return true;
    }
    public static boolean hasWon() {
        for(int i = 0; i < 3; i++) {
            if((grid[i][0] == grid[i][1] && grid[i][0] == grid[i][2]) && Character.isAlphabetic(grid[i][0]))
                return true;
            if((grid[0][i] == grid[1][i] && grid[0][i] == grid[2][i]) && Character.isAlphabetic(grid[0][i]))
                return true;
        }
        if((grid[0][0] == grid[1][1] && grid[0][0] == grid[2][2]) && Character.isAlphabetic(grid[0][0]))
            return true;
        return ((grid[2][0] == grid[1][1] && grid[2][0] == grid[0][2]) && Character.isAlphabetic(grid[2][0]));
    }
    public static void printTable() {
        System.out.printf("%-5s%-5d%-5d%d%n", "", 1, 2, 3);
        for(int y = 0; y < 3; y++) {
            System.out.printf("%-5d", y+1);
            for(int x = 0; x < 3; x++) {
                System.out.printf("%-5c", grid[x][y]);
            }
            System.out.println();
        }
    }
    public static int getNumber(int min, int max, String message) {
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
}
