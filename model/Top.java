package model;
public class Top extends ClothingItem {
    
 public Top(String itemType, String colour) {
        super("Top", itemType, colour);
    }
    @Override 
        public int getFormality() {
            switch (getItemType()) {
                case "Blouse":
                    return 2;
                default:
                        return 1;
            }
        }
}
