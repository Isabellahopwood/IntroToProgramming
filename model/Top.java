package model;
public class Top extends ClothingItem {
    
 public Top(String itemType, String colour) {
        super("Top", itemType, colour);
    }
    @Override 
        public int getFormality() {
            if(getItemType().equals("Blouse")) {
                    return 2;
                }
                 else {
                     return 1;
            }
        }
}
