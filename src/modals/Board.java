package modals;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {
    int size;
    List<Entity> entities = new ArrayList<Entity>();
    Map<Integer,Entity> entitypos=new HashMap<Integer,Entity>();
    public Board(int size) {
        this.size = size;
    }
    public int getSize() {
        return size;
    }
    public void setSize(int size) {
        this.size = size;
    }
    public boolean isempty(int pos){
        if(entitypos.containsValue(pos)){
            return false;
        }
        return true;
    }
    public List<Entity> getEntities() {
        return entities;
    }
    public void addEntity(String entityType,int startPos,int endPos){
        Entity entity;
        if(entityType.equalsIgnoreCase("Snake")){
            entity = new SnakeEntity(startPos,endPos);
        }
        else{
            entity = new LadderEntity(startPos,endPos);
        }
        entities.add(entity);
        entitypos.put(startPos,entity);
        return;
    }
    public Map<Integer,Entity> getEntitypos(){
        return entitypos;
    }
}
