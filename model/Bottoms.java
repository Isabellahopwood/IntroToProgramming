package model;
public class Bottoms extends ClothingItem {
    
 public Bottoms(String itemType, String colour) {
        super("Bottoms", itemType, colour);
    }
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

