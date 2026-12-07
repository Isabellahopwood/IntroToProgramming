package model;
public class Bottoms extends ClothingItem {
    
 public Bottoms(String itemType, String colour) {
        super("Bottoms", itemType, colour);
    }
    @Override 
        public int getFormality() {
            switch (getItemType()) {
                case "Trousers":
                    return 2;
                default:
                        return 1;
            }
        }
    
}

