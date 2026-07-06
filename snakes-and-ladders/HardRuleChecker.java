class HardRuleChecker extends RuleChecker {

    @Override
    int applySpecialRules(int pos, Player player, int boardSize) {
        int limit = boardSize * boardSize;
        if (pos > limit) {
            System.out.println("Overshot the board, stay put.");
            return player.pos;
        }
        return pos;
    }
}
