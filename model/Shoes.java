package model;
public class Shoes extends ClothingItem {

    public Shoes(String itemType, String colour) {
        super( "Shoes", itemType, colour); }

        @Override 
        public int getFormality() {
            if(getItemType().equals("Heels")) {
                    return 3; 
            }
            else if(getItemType().equals("Boots")) {
                    return 2;
            }
            else {
                        return 1;
            }
        }
}
