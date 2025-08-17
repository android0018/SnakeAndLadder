package IObserver;

public class NotifyMe extends Observer {
    @Override
    public void update(String arg){
     System.out.println("[Notification] "+arg);
    }
}
