package KTPlays;

import java.util.Scanner;
import java.util.HashMap;

public class Main {

    public static void main(String[] args){

        Scanner Reader = new Scanner(System.in);

        boolean running = true;
        Inventory inventory = new Inventory();
        int playerGold = 0;
        int actionPoints = 50;
        int gatheringEXP = 0;
        int gatheringLVL = 1;


        HashMap<String, Integer> gatheringTable = new HashMap<String, Integer>();
        //name and the weight of each item
        gatheringTable.put("junk", 55);
        gatheringTable.put("mushroom", 28);
        gatheringTable.put("pretty flower", 15);
        gatheringTable.put("shiny gem", 2);


        while (running){
            System.out.println("What would you like to do?");
            System.out.println("1. Gather");
            System.out.println("5. Check inventory");
            System.out.println("0. Exit");

            int choice = Reader.nextInt();

        switch (choice) {
            case 1: {

                // need a list of random items to gather, weighted differently
                //weights change depending on level? unsure here
                //action points to deplete or will this run forever?
                // loop this function until either action points are depleted or user tells system to stop
                // delay in action - random time between 1-5sec?
                //experience towards gathering level?

                if (actionPoints > 0){

                System.out.println("-----------------");
                System.out.println("Gathering started");
                System.out.println("-----------------");

                inventory.addItems("mushroom", 1);
                System.out.println("You gather a mushroom" );
                System.out.println("-----------------");

                gatheringEXP ++;
                actionPoints --;

                if (gatheringEXP >= 100){
                    gatheringLVL++;
                    gatheringEXP = 0;
                    actionPoints = +5;
                    }
                }

                else{
                    System.out.println("No action points.");
                }
                break;
            }

            case 5:{
                inventory.printInventory();
                break;
                }

            case 0: {
                running = false;
                System.out.println("-------");
                System.out.println(" End.");
                System.out.println("-------");
                break;
            }

            default:{
                System.out.println("Invalid selection");
            }
        }
        }

    }
    public static void itemWeights(HashMap<String,Integer> table) {
        int total = 0;
        for (int weight : table.values()) {
            total += weight;
        }
        System.out.println(total);

        int randNum = (int)(Math.random() * total);
        int whatLoot = 0;
        for (int weight: table.values()){
            whatLoot = total - randNum;
            if (whatLoot == 0){
                return;
            }
        }

    return;
    }

}

