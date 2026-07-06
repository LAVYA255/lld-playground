import java.util.List;

class Game {

    int boardSize;
    int numPlayers;
    Board board;
    List<Player> participants;
    RuleChecker ruleChecker;
    boolean isActive;

    public Game(int boardSize, int numPlayers, Board board, List<Player> participants, RuleChecker ruleChecker) {
        this.boardSize = boardSize;
        this.numPlayers = numPlayers;
        this.board = board;
        this.participants = participants;
        this.ruleChecker = ruleChecker;
        this.isActive = true;
    }

    public void start() {
        int currentTurn = 0;
        while (isActive) {
            Player activePlayer = participants.get(currentTurn % numPlayers);
            System.out.println("\n" + activePlayer.playerName + "'s turn");
            isActive = ruleChecker.processTurn(activePlayer, board, boardSize);
            currentTurn++;
        }
    }
}
