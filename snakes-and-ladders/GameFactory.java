class GameFactory {

    public static Game createGame(int size, int totalPlayers, String mode) {
        Board gameBoard = new Board(size);
        gameBoard.setup();

        PlayerFactory pFactory = new PlayerFactory();
        RuleChecker gameRuleChecker;

        if (mode.equalsIgnoreCase("easy")) {
            gameRuleChecker = new EasyRuleChecker();
        } else {
            gameRuleChecker = new HardRuleChecker();
        }

        return new Game(size, totalPlayers, gameBoard, pFactory.makePlayers(totalPlayers), gameRuleChecker);
    }
}
