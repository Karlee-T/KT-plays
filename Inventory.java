package KTPlays;
import java.util.HashMap;

public class Inventory {

    private HashMap<String, Integer> inventoryItems = new HashMap<String, Integer>();

    //constructor that runs when i write new Inventory()
    public Inventory(){

    }

    //method: adds an item
    public void addItems(String name, int amount){
        int current = inventoryItems.getOrDefault(name, 0);
        inventoryItems.put(name, current + amount);

    }

    //method: prints the inventory when requested
    public void printInventory(){
        for (String name: inventoryItems.keySet()){
            int value = inventoryItems.get(name);
            System.out.println(name + " " + value);
        }
    }


}
