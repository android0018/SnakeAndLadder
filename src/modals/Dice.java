package modals;

public class Dice {
    public int face;
    public Dice(int face) {
        this.face = face;
    }
    public int Roll(){
        return (int)Math.floor(Math.random()*face)+1;
    }
}
