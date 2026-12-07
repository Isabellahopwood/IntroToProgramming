package model;
public class Dress extends ClothingItem {
    
 public Dress(String itemType, String colour) {
        super("Dresses", itemType, colour);
    }
    @Override 
        public int getFormality() {
            switch (getItemType()) {
                case "Mini Dress":
                    return 3;
                default:
                        return 2;
            }
        }
    
}
