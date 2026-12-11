package model;
public class Jacket extends ClothingItem {
    
 public Jacket(String itemType, String colour) {
        super("Jackets", itemType, colour);
    }
    @Override 
        public int getFormality() {
            if(getItemType().equals("Leather Jacket") || getItemType().equals("Trench Coat")) {
                    return 2; 
            }
            else {
                   return 1;
            }
        }
    
}