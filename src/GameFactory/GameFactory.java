package GameFactory;

import Rule.StandardRule;

public class GameFactory {
    public static Game makeGame(int size,String gameRules){
        Game game;
        if(gameRules=="StandardRules"){
            game=Game.getInstance(size, new StandardRule());
        }
        else{
            game=null;
            System.out.println("Enter the correct game rules to proceed");
        }
        return game;
    }
}
