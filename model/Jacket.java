package model;
public class Jacket extends ClothingItem {
    
 public Jacket(String itemType, String colour) {
        super("Jackets", itemType, colour);
    }
    @Override 
        public int getFormality() {
            switch (getItemType()) {
                case "Leather Jacket":
                case"Trench Coat":
                    return 2;
                default:
                        return 1;
            }
        }
    
}