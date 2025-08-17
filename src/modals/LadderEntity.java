package modals;

public class LadderEntity extends Entity{

    public LadderEntity(int startPos, int endPos){
        super(startPos, endPos);
    }

    @Override
    public String EntityType() {
        return "Ladder";
    }

}
