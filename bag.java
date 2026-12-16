import java.util.ArrayList;

public class Bag<T> {
  private ArrayList<T> items  = new ArrayList<>();

  // add an item to the bag
  public void add(T item){
    items.add(item);
  }

  //removes one occurrence of an item from the bag, if it exists
  public void remove(T item){
    items.remove(item);
  }
  
  //returns true if the item exists
  public boolean contains(T target_item){
    for(T item : items) {
      if(item.equals(target_item)){
        return true;
      }
    }
    return false;
  }

  //returns the number of occurrences of the item, or 0 if none exist
  public int count(T target_item){
    int counter = 0;
    for(T item : items){
      if(item.equals(target_item)){
        counter++;
      }
    }
    return counter;
  }

  //returns bag contents as a string
  @Override
  public String toString(){
    return items.toString();
  }
}
