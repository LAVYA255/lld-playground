abstract class RuleChecker {

    public boolean processTurn(Player player, Board board, int boardSize) {
        int diceRoll = board.diceObj.throwDice();
        System.out.println(player.playerName + " rolled: " + diceRoll);

        int updatedPos = player.pos + diceRoll;
        updatedPos = checkBoardElements(updatedPos, board);
        updatedPos = applySpecialRules(updatedPos, player, boardSize);

        player.pos = updatedPos;
        System.out.println(player.playerName + " is now at: " + player.pos);

        if (player.pos >= boardSize * boardSize) {
            System.out.println(player.playerName + " wins!");
            return false;
        }
        return true;
    }

    private int checkBoardElements(int currentPos, Board board) {
        if (board.snakeMap.containsKey(currentPos)) {
            System.out.println("Snake got you! Move down.");
            return board.snakeMap.get(currentPos);
        }
        if (board.ladderMap.containsKey(currentPos)) {
            System.out.println("Ladder! Climb up.");
            return board.ladderMap.get(currentPos);
        }
        return currentPos;
    }

    abstract int applySpecialRules(int pos, Player player, int boardSize);
}
