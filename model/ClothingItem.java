package model;
public class ClothingItem {
    private String category; //private so other classes can't change them directly 
    private String itemType;
    private String colour;

    public ClothingItem(String category, String itemType, String colour) { //telling Java every clothing item has a category, clothing type & colour
        //constructor
        this.category = category;  //stores the three values 
        this.itemType = itemType; 
        this.colour = colour;
    }
        public String getCategory() { //how other classes read the private fields
            return category;                               
        }
        public String getItemType() {
            return itemType;
        }
        public String getColour() {
            return colour;
        }
        public int getFormality() {
            return 1;
        }
    
    public String toString() {
        return category + " - " + colour + " " + itemType;
    }
}