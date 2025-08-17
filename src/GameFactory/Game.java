package GameFactory;

import IObserver.Observer;
import Rule.Rule;
import modals.Board;
import modals.Dice;
import modals.Player;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Game {
    private static Game instance;
    private Deque<Player> players= new ArrayDeque<>();
    private List<Observer> observers= new ArrayList<>();
    private Board board;
    private Dice dice;
    private Rule gameRules;
    int size;
    boolean hasWon=false;
    private Game(int size,Rule gameRules){
        this.gameRules = gameRules;
        this.size = size;
    };
    public static Game getInstance(int size,Rule gameRules) {
        if (instance == null) {
            synchronized (Game.class) {
                if (instance == null) {
                    instance = new Game(size,gameRules);
                }
            }
        }
        return instance;
    }

    public Board getBoard() {
        return board;
    }
    public Dice getDice() {
        return dice;
    }
    public void setGameStatus(){
        hasWon=true;
        return;
    }
    public boolean getGameStatus(){
        return hasWon;
    }
    public void setDice(Dice dice) {
        this.dice = dice;
    }
    public void setBoard(Board board) {
        this.board = board;
    }

    public Rule getGameRules() {
        return gameRules;
    }
    public List<Observer> getObservers() {
        return observers;
    }

    public Deque<Player> getPlayers() {
        return players;
    }
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    public void addPlayer(Player player) {
        players.add(player);
    }

    public void notifyOb(String arg){
        for(Observer observer:observers){
            observer.update(arg);
        }
        return;
    }

}
