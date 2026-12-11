package model;
// parent class which holds the details of every item of clothing
//private fields so other classes can read them through the getters but not change anything
public class ClothingItem {
    private String category;  
    private String itemType;
    private String colour;

    public ClothingItem(String category, String itemType, String colour) { 
        
        this.category = category;   
        this.itemType = itemType; 
        this.colour = colour;
    }
        public String getCategory() { 
            return category;                               
        }
        public String getItemType() {
            return itemType;
        }
        public String getColour() {
            return colour;
        }
        //returns a default 1 as casual & each subclass overrides with its own formality rules
        public int getFormality() {
            return 1;
        }
    
    public String toString() {
        return category + " - " + colour + " " + itemType;
    }
}