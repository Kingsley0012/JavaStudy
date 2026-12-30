package dev.lpa.ArrayListTesting;

import java.util.ArrayList;
import java.util.Arrays;

record GroceryItems(String name, int price, int amount) {

    public GroceryItems(String name){
        this(name, 1, 1);
    }
}

public class Main {
    static void main() {
        GroceryItems[] Items = new GroceryItems[3];
        Items[0] = new GroceryItems("bread");
        Items[1] = new GroceryItems("PS5", 1, 1_000_000);
        Items[2] = new GroceryItems("Xbox", 1, 500_000);
        System.out.println(Arrays.toString(Items));


        ArrayList<GroceryItems> GroceryList = new ArrayList<>();
        GroceryList.add(Items[0]);
        GroceryList.add(Items[1]);
        GroceryList.add(Items[2]);
    }



}
