import java.util.ArrayList;

public class Bag<T> {
  private ArrayList<T> items  = new ArrayList<>();

  public void add(T item){
    items.add(item);
  }

  public void remove(T item){
    items.remove(item);
  }
  
}
