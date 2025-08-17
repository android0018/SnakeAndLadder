import GameFactory.Game;
import GameFactory.GameFactory;
import IObserver.NotifyMe;
import IObserver.Observer;
import modals.Board;
import modals.Dice;
import modals.Entity;
import modals.Player;

import java.util.*;
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Player p1=new Player(1,"Akshat",0);
        Player p2=new Player(2,"Kritin",0);
        System.out.println("Started");
        Observer observer = new NotifyMe();
        Game game= GameFactory.makeGame(100,"StandardRules");
        game.addObserver(observer);
        game.addPlayer(p1);
        game.addPlayer(p2);
        game.setBoard(new Board(100));
        game.setDice(new Dice(6));
        game.getBoard().addEntity("Snake",37,3);
        game.getBoard().addEntity("Snake",48,16);
        game.getBoard().addEntity("Snake",28,10);
        game.getBoard().addEntity("Snake",75,32);
        game.getBoard().addEntity("Snake",96,42);
        game.getBoard().addEntity("Snake",94,71);
        game.getBoard().addEntity("Ladder",4,56);
        game.getBoard().addEntity("Ladder",14,55);
        game.getBoard().addEntity("Ladder",12,50);
        game.getBoard().addEntity("Ladder",41,79);
        game.getBoard().addEntity("Ladder",22,58);
        game.getBoard().addEntity("Ladder",54,88);

        Scanner sc=new Scanner(System.in);
        game.notifyOb("Game started");
        while(!game.getGameStatus()){
            Player curPlayer = game.getPlayers().peekFirst();
            game.notifyOb(curPlayer.getPlayerName()+" Your Current Position :"+curPlayer.getPosition());
            game.notifyOb("Roll the dice");
            sc.nextLine();
            int rolval= game.getDice().Roll();
            game.notifyOb("Dice roll value is : "+rolval);
            int pos=curPlayer.getPosition();
            if(game.getGameRules().validMove(pos,100,rolval)){
                int finalPos= game.getGameRules().calculateNewPos(pos,rolval,game.getBoard());
                game.notifyOb(curPlayer.getPlayerName()+"'s final osition : "+finalPos);
                curPlayer.setPosition(finalPos);
                if(game.getGameRules().hasWon(finalPos,100)){
                    game.setGameStatus();
                    game.notifyOb(curPlayer.getPlayerName()+ " Won the game");
                }
            }
            else{
                game.notifyOb("Invalid move");
            }
            game.getPlayers().pollFirst();
            game.getPlayers().addLast(curPlayer);
        }

        game.notifyOb("Game over , thanks for your time");

    }
}