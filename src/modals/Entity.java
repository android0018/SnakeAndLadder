package modals;

public abstract class Entity {
     int startpos;
     int endpos;

     public Entity(int startpos, int endpos){
         this.startpos = startpos;
         this.endpos = endpos;
     }
     abstract public String EntityType();
     public int getStartPos(){
         return startpos;
     }
     public int getEndPos(){
         return endpos;
     }
}
