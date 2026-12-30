class BagDemo{
  
  public static void main(String[] args){
    Bag<String> bag = new Bag<>();
    Bag<String> otherBag = new Bag<>();

    //add elements to bag
    bag.add("apple");
    bag.add("pineapple");
    bag.add("apple");
    bag.add("pineapple");
    bag.add("orange");
    bag.add("apple");
    bag.add("pear");
    bag.add("cherry");

    //add elements to otherBag
    otherBag.add("paper towels");
    otherBag.add("paper towels");
    otherBag.add("sponge");
    otherBag.add("dish soap");
    otherBag.add("toilet paper");
    otherBag.add("toilet paper");
    otherBag.add("toilet paper");
    otherBag.add("dish towel");
    otherBag.add("shampoo");
    otherBag.add("conditioner");
    otherBag.add("apple");

    //print the bag contents
    System.out.println("Bag contents:");
    System.out.println(bag);
    

    //print the otherBag contents
    System.out.println("Other Bag contents:");
    System.out.println(otherBag);
    System.out.println("------------------------------");
    
    // print the size of both bags using the size method
    System.out.println("Original Bag size:");
    System.out.println(bag.size());

    System.out.println("Other Bag size:");
    System.out.println(otherBag.size());
    System.out.println("------------------------------");

    //merge two bags together using merge()
    bag.merge(otherBag);
    System.out.println("Merged bags:");
    System.out.println(bag);
    System.out.println("------------------------------");

    //create a new bag containing only the distinct elements using distint()
    Bag<String> distinctBag = bag.distinct();
    System.out.println("Distinct bag:");
    System.out.println(distinctBag);
    System.out.println("Distinct size: " + distinctBag.size());
  }
}