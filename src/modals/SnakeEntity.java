package modals;

public class SnakeEntity extends Entity{
    public SnakeEntity(int startPos, int endPos) {
        super(startPos, endPos);
    }
    @Override
    public String EntityType() {
        return "Snake";
    }
}
