import java.util.ArrayList;

public class Bag<T> {
  private ArrayList<T> items  = new ArrayList<>();
  private ArrayList<T> otherBag = new ArrayList<>();

  // add an item to the bag
  public void add(T item){
    items.add(item);
  }

  //removes one occurrence of an item from the bag, if it exists
  public void remove(T item){
    items.remove(item);
  }
  
  //returns true if the item exists
  public boolean contains(T targetItem){
    for(T item : items) {
      if(item.equals(targetItem)){
        return true;
      }
    }
    return false;
  }

  //returns the number of occurrences of the item, or 0 if none exist
  public int count(T targetItem){
    int counter = 0;
    for(T item : items) {
      if(item.equals(targetItem)){
        counter++;
      }
    }
    return counter;
  }

  //returns the total number of elements in the bag including duplicates
  public int size(){
    return items.size();
  }

  // merges elements of the otherBag into the current bag
  public void merge(Bag<T> otherBag){
    if(otherBag == null) {
      return;
    }
    for (T item : new ArrayList<>(otherBag.items)) {
      add(item);
    }
  }

  //return a new bag that contains only the distinct elements from the current bag
  public Bag<T> distinct(){
    Bag<T> distinctBag = new Bag<>();
    for (T item : items) {
      if(!distinctBag.contains(item)) {
        distinctBag.add(item);
      }
    }
    return distinctBag;
  }

  //returns bag contents as a string
  @Override
  public String toString(){
    return items.toString();
  }
}
