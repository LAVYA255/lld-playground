import java.util.Random;

class Dice {
    Random rand = new Random();

    public int throwDice() {
        return rand.nextInt(6) + 1;
    }
}
