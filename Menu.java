package restaurantmanagementapp;

import java.util.ArrayList;

public class Menu {

    private ArrayList<MenuItem> items;

    public Menu() {
        this.items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public ArrayList<MenuItem> getItems() {
        return items;
    }

    @Override
    public String toString() {
        String st = "Menu";
        for (MenuItem item : items) {
            st += item.toString() + "\n";
        }
        return st;
    }

}//Menu
