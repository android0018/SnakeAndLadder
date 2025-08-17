package modals;

public class Player {
    private int playerId;
    private String playerName;
    private int position;

    public Player(int playerId, String playerName, int position) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.position = position;
    }
    public int getPlayerId() {
        return playerId;
    }
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }
    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
    public int getPosition() {
        return position;
    }
    public void setPosition(int position) {
        this.position = position;
    }
}