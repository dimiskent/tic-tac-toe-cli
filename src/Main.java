public class Main {
    public static void main(String[] args) {
        Input myInput = new Input();
        Game game = new Game();
        do {
            game.play();
        } while(myInput.getContinue());
        myInput.close();
    }
}
