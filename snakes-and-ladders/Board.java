import java.util.*;

class Board {

    int size;
    Map<Integer, Integer> snakeMap = new HashMap<>();
    Map<Integer, Integer> ladderMap = new HashMap<>();
    Dice diceObj = new Dice();

    public Board(int size) {
        this.size = size;
    }

    public void setup() {
        SnakeGenerator.fill(snakeMap, size);
        LadderGenerator.fill(ladderMap, size);
    }
}
