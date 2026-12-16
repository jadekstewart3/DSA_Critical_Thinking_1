class BagDemo{
  
  public static void main(String[] args){
    Bag<String> bag = new Bag<>();

    //add elements to bag
    bag.add("apple");
    bag.add("pineapple");
    bag.add("apple");
    bag.add("pineapple");
    bag.add("orange");
    bag.add("apple");
    bag.add("pear");
    bag.add("cherry");

    //print the bag contents
    System.out.println("Bag contents:");
    System.out.println(bag);
    System.out.println("------------------------------");
    
    // test contains for a few elements
    System.out.println("Contains apple? " + bag.contains("apple"));
    System.out.println("Contains grape? " + bag.contains("grape"));
    System.out.println("Contains pineapple? " + bag.contains("pineapple"));
    System.out.println("Contains rambutan? " + bag.contains("rambutan"));
    System.out.println("------------------------------");

    //test count for a few elements
    System.out.println("Count of apple: " + bag.count("apple"));
    System.out.println("Count of cherry: " + bag.count("cherry"));
    System.out.println("Count of pineapple: " + bag.count("pineapple"));
    System.out.println("Count of grape: " + bag.count("grape"));
    System.out.println("------------------------------");

    //remove a pear
    bag.remove("pear");
    
    //print bag contents
    System.out.println("Bag contents: ");
    System.out.println(bag);

    //check for pear presence
    System.out.println("Contains pear? " + bag.contains("pear"));
    System.out.println("Count of pear: " + bag.count("pear"));
    System.out.println("------------------------------");

    //remove apple
    bag.remove("apple");
    
    // print bag contents again
    System.out.println("Bag contents: ");
    System.out.println(bag);

    //only on occurence of apple was removed
    System.out.println("Contains apple? " + bag.contains("apple"));
    System.out.println("Count of apple: " + bag.count("apple"));
  }
}