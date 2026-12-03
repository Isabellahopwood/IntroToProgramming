public class ClothingItem {
    private String category; //private so other classes can't change them directly 
    private String itemType;
    private String colour;
    private int formality; // 1 = casual , 2 = smart casual, 3 = smart

    public ClothingItem(String category, String itemType, String colour) { //telling Java every clothing item has a category, clothing type & colour
        //constructor
        this.category = category;  //stores the three values 
        this.itemType = itemType; 
        this.colour = colour;
        this.formality = workOutFormality(itemType); //decides the formality from the type by calling workOutFormality
    }

    private int workOutFormality(String itemType) {
        switch(itemType) {
            case "Blouse": //all return formality 2 (smart casual)
            case "Trousers":
            case "Boots":
            case "Midi Dress":
            case "Maxi Dress":
            case "Trench Coat":
            case "Leather Jacket":
                return 2;
            case "Heels": //return formality 3 (smart)
            case "Mini Dress":
                return 3;
            default:
                return 1; //everything else is casual 
        }
    }

        public String getCategory() { //how other classes read the private fields
            return category; //getters
        }
        public String getItemType() {
            return itemType;
        }
        public String getColour() {
            return colour;
        }
        public int getFormality() {
            return formality;
        }
    
    public String toString() {
        return category + " - " + colour + " " + itemType;
    }
}