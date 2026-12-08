package model;
public class Wardrobe { //stores the items
    private ClothingItem[] items = new ClothingItem[50]; //Array that holds up to 50 items
    private int itemAmount = 0; 

    public boolean addItem(ClothingItem item) {
        if (itemAmount >= items.length) { 
            return false; // return false if the wardrobe is full
        }
        items[itemAmount] = item; //puts the item into the first free slot, adds 1 to the count and returns true
        itemAmount = itemAmount + 1; 
        return true;

    }
    //removes the item at the number the user sees
    //returns false if the number isn't in the wardrobe

    public boolean removeItem(int number) {
        if (number < 1 || number > itemAmount) { //rejects numbers below 1 or above itemCount
            return false;
        } //move every later item one place to the left to close the gap
        for(int i = number - 1; i < itemAmount - 1; i++) {
            items[i] = items[i + 1];
        }
        itemAmount = itemAmount - 1;
        return true;
    }
    public int getItemAmount() { 
        return itemAmount;
    }
    public void viewItems() { //prints the numbered list of items
        for(int i = 0; i < itemAmount; i++) {
            System.out.println((i + 1) + ". " + items[i]); //i+1 is the number shown at the start of the line
        }//items[i] is the item at position i in the array
    }
       
        public boolean suggestItem(String category, int minFormality, int maxFormality) {
            for(int i = 0; i < itemAmount; i++) {
                int formality = items[i].getFormality();
                if(items[i].getCategory().equals(category) && formality >= minFormality && formality <= maxFormality) {
                    System.out.println(items[i]);
                    return true;
                }
            }
            return false;
        
                  } 
            }
        
    


    
