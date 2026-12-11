package model;
//Holds up to 50 clothing items and keeps track of how many items are stored in wardrobe 
//Adds, removes, views and suggests items 
public class Wardrobe { 
    private ClothingItem[] items = new ClothingItem[50]; 
    private int itemAmount = 0; 

    //Adds item into wardrobe if the wardrobe has less than 50 items in it
    //rejects item if there are already 50 items in wardrobe 
    public boolean addItem(ClothingItem item) {
        if (itemAmount >= items.length) { 
            return false; 
        }
        items[itemAmount] = item; //puts the item into the first free slot and adds 1 to the count
        itemAmount = itemAmount + 1; 
        return true;

    }
    
    //removes the item at the number the user sees
    public boolean removeItem(int number) {
        if (number < 1 || number > itemAmount) { 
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
            System.out.println((i + 1) + ". " + items[i]); 
        }
    }
       
        //checks for item which fits the formality range in the correct category 
        //loops through items in wardrobe and prints item if found 
        //if no matches are found it returns false and prints nothing 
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
        
    


    
