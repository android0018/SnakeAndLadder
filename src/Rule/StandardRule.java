package Rule;

import modals.Board;
import modals.Entity;

import java.util.Map;

public class StandardRule implements Rule{
    @Override
    public boolean validMove(int pos,int size,int dice){
        if(pos+dice>size){
            return false;
        }
        return true;
    }

    @Override
    public boolean hasWon(int pos,int size){
        if(pos==size){
            return true;
        }
        return false;
    }

    @Override
    public int calculateNewPos(int pos,int diceval,Board board){
        int newPos=pos+diceval;
        if(board.getEntitypos().containsKey(newPos)){
            newPos=board.getEntitypos().get(newPos).getEndPos();
        }
        return newPos;
    }
}
