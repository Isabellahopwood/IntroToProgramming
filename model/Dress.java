package model;
public class Dress extends ClothingItem {
    
 public Dress(String itemType, String colour) {
        super("Dresses", itemType, colour);
    }
    @Override 
        public int getFormality() {
            if (getItemType().equals("Mini Dress")) {
                    return 3;
            }
                else {
                        return 2;
            }
        }
    
    }
