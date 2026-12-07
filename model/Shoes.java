package model;
public class Shoes extends ClothingItem {

    public Shoes(String itemType, String colour) {
        super( "Shoes", itemType, colour); }

        @Override 
        public int getFormality() {
            switch (getItemType()) {
                case "Heels":
                    return 3;
                case "Boots":
                    return 2;
                default:
                        return 1;
            }
        }
}
