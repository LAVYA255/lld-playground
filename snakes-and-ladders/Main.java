public class Main {
    public static void main(String[] args) {
        Game myGame = GameFactory.createGame(10, 2, "hard");
        myGame.start();
    }
}
