package codesignal.loops;

import java.util.ArrayList;

class ListTest {
    public static void main(String[] args) {
        // Travel Packing List and Selection
        ArrayList<String> packingList = new ArrayList<>();
        packingList.add("clothes");
        packingList.add("toothbrush");
        packingList.add("passport");
        packingList.add("camera");

        String itemToCheck = "passport";
        boolean isItemPacked = false;
        int itemIndex = -1;

        // TODO: Check if the itemToCheck is in the packingList and find its index
        for (int i = 0; i < packingList.size(); i++) {
            if (packingList.get(i).equals(itemToCheck)) {
                isItemPacked = true;
                itemIndex = i;
                break;
            }
        }
        // TODO: Update isItemPacked based on whether the item is found in the list
        // TODO: If the item is not in the list, keep itemIndex as -1

        // Print out the results
        System.out.println("Is the item packed? " + isItemPacked);
        System.out.println("Item index: " + itemIndex);
    }
}