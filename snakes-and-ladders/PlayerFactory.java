import java.util.*;

class PlayerFactory {

    public List<Player> makePlayers(int total) {
        List<Player> players = new ArrayList<>();

        for (int j = 1; j <= total; j++) {
            players.add(new Player("Player" + j));
        }

        return players;
    }
}
