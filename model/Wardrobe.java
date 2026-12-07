package model;
public class Wardrobe { //stores the items
    private ClothingItem[] items = new ClothingItem[50]; //up to 50 items
    private int itemCount = 0; //how many items are really in the wardrobe

    public boolean addItem(ClothingItem item) {
        if (itemCount >= items.length) { 
            return false; // return false if the wardrobe is full
        }
        items[itemCount] = item; //puts the item into the first free slot, adds 1 to the count and returns true
        itemCount = itemCount + 1; 
        return true;

    }
    //removes the item at the number the user sees
    //returns false if the number isn't in the wardrobe

    public boolean removeItem(int number) {
        if (number < 1 || number > itemCount) { //rejects numbers below 1 or above itemCount
            return false;
        } //move every later item one place to the left to close the gap
        for(int i = number - 1; i < itemCount - 1; i++) {
            items[i] = items[i + 1];
        }
        itemCount = itemCount - 1;
        return true;
    }
    public int getItemCount() { //lets StyleMe read the count 
        return itemCount;
    }
    public void viewItems() { //prints the numbered list of items
        for(int i = 0; i < itemCount; i++) {
            System.out.println((i + 1) + ". " + items[i]); //i+1 is the number shown at the start of the line
        }//items[i] is the item at position i in the array
    }
        // casual day - lowest formality - 1, highest - 1
        //uni - lowest - 1, highest - 2
        //work - lowest - 2, highest 2
        //night out - lowest 2, highest - 3
        //prints the first item in this category that fits, returns true if one was found
        public boolean suggestItem(String category, int minFormality, int maxFormality) {
            for(int i = 0; i < itemCount; i++) {
                int formality = items[i].getFormality();
                if(items[i].getCategory().equals(category) && formality >= minFormality && formality <= maxFormality) {
                    System.out.println(items[i]);
                    return true;
                }
            }
            return false;
        
                  } 
            }
        
    


    
