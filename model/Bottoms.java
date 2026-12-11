package model;
//subclass which inherits clothing item details & getters
//All child classes follow the same pattern
public class Bottoms extends ClothingItem {
    
 public Bottoms(String itemType, String colour) {
        super("Bottoms", itemType, colour);
    }

    //replaces the default 1 in ClothingItem
    //Sets formality of each item type which matches appropriate occasion
    @Override 
        public int getFormality() {
            if(getItemType().equals("Trousers")) {
                    return 2;
            }
            else {
                        return 1;
            }
        }
    
}

