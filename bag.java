import java.util.ArrayList;

public class Bag<T> {
  private ArrayList<T> items  = new ArrayList<>();

  public void add(T item){
    items.add(item);
  }

  public void remove(T item){
    items.remove(item);
  }
  
  public boolean contains(T target_item){
    for(T item : items) {
      if(item.equals(target_item)){
        return true;
      }
    }
    return false;
  }

  public int count(T target_item){
    int counter = 0;
    for(T item : items){
      if(item.equals(target_item)){
        counter++;
      }
    }
    return counter;
  }
}
