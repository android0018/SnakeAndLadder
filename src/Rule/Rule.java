package Rule;

import modals.Board;

public interface Rule {
    public boolean validMove(int pos,int size,int dice);
    public boolean hasWon(int pos,int size);
    public int calculateNewPos(int pos,int diceval,Board board);

}
