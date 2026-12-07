package view;
import java.util.Scanner;

import model.Bottoms;
import model.ClothingItem;
import model.Dress;
import model.Jacket;
import model.Shoes;
import model.Top;
import model.Wardrobe;
public class StyleMe {
    public static void displayWelcome() { // method displays welcome message

        
         System.out.println("Hello and welcome to StyleMe!\nStyleMe is a personal wardrobe assistant which will allow you to enter clothing items of your choice, select an occasion and receive a suggested outfit for the occasion! ");

    
    }

    public static void displayMenu() { // method displays menu options

         System.out.println("Please select an option of your choice to proceed:");

        System.out.println("Option 1: Add a clothing item to your wardrobe\nOption 2: View your wardrobe\nOption 3: Remove an item from your wardrobe\nOption 4: Choose an occasion\nOption 5: Exit");
    }


    public static String chooseColour(Scanner scanner, String[] colours) { //method 
        System.out.println("Please select a colour");
        for(int i = 0; i <colours.length; i++) { //loops through colours, i is the loop counter, colours.length is the arrays length
            System.out.println((i+1) + ": " + colours[i]); //i+1 adds 1 to index so user sees option starting at 1
        // colours[i] retrieves colour from array at current position- the item at posititon i  
        }

        int colourChoice = readNumber (scanner, 1, colours.length);

        return colours[colourChoice - 1]; //-1 converts the number the user sees into the array index and returns the colour
    }



    public static String chooseType(Scanner scanner, String[] types) { //passing the array in as a parameter, one method works for each type
        System.out.println("Please select a type"); //parameters allow the method to receive Strings + method uses that text 
        for (int i = 0; i < types.length; i++) { //array of clothing types
            System.out.println((i + 1) + ": " + types[i]);
        }
        int typeChoice = readNumber(scanner, 1, types.length);

        return types[typeChoice - 1]; //converts the users number into an index and returns the string at that index
    }



public static int readNumber (Scanner scanner, int min, int max) {
    int choice = 0;
    boolean valid = false;

    while(valid == false){ //keep looping whilst the value is false and doesn't meet min/max requirement 
     if (scanner.hasNextInt()) {
        choice = scanner.nextInt();
        if(choice >= min && choice <= max) {
            valid = true;
        }
        else {
            System.out.println("Please enter a number between " + min + " and " + max);
        }
      }
      else {
        System.out.println("That isn't a number. please enter a number between " + min + " and " + max);
      }
      scanner.nextLine();
    }
    return choice;
}




    //print a suggestion for one category,or a message if nothing suits
    public static void suggestOrExplain(Wardrobe wardrobe, String category, int minFormality, int maxFormality) { // method that prints a matching item if there is one + returns true if is found or false if not
        if(wardrobe.suggestItem(category, minFormality, maxFormality) == false) { //checks whether the answer is false meaning nothing was suitable for occasion
            System.out.println("No suitable " + category + " in your wardrobe"); //print
        }
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        Wardrobe wardrobe = new Wardrobe(); //creates wardrobe

        displayWelcome(); //displays welcome message

         String [] tops = {"T-Shirt" , "Crop Top" , "Blouse"}; //array of types of tops 
         String [] bottoms = {"Trousers" , "Jeans" , "Shorts"}; //array of types of bottoms
         String [] colours = {"Black", "White", "Pink", "Yellow", "Brown", "Red"};
         String [] shoes = {"Trainers", "Heels", "Boots"};
         String [] dresses = {"Mini Dress", "Midi Dress", "Maxi Dress"};
         String [] jackets = {"Puffer Coat", "Trench Coat", "Leather Jacket"};

        boolean running = true; //controls the menu loop

        while(running) { //repeats until the user exits


        displayMenu(); //displays menu 

        int option = readNumber(scanner, 1, 5);
        System.out.println("You selected: " + option);
        
       
        
    if (option == 1) {

        System.out.println(" You have chosen to add an item of clothing to your wardrobe.\nPlease select a clothing category:\n1: Tops\n2: Bottoms\n3: Shoes\n4: Dresses\n5: Jackets & coats");

      int response = readNumber(scanner, 1, 5);

      String category;
      String[] types;
    
   if(response == 1) {
    category = "Top";
    types = tops; 
   }
   else if (response == 2) {
    category = "Bottoms";
    types = bottoms;
   }
   else if (response == 3) {
    category = "Shoes";
    types = shoes;
   }
   else if (response == 4) {
    category = "Dresses";
    types = dresses;
   }
   else {
    category = "Jackets";
    types = jackets;
   }

   String selectedType = chooseType( scanner , types); //gets the users item choice
   String selectedColour = chooseColour(scanner , colours); //gets users colour choice

   ClothingItem newItem;
   if (category.equals("Shoes")) {
    newItem = new Shoes(selectedType, selectedColour);
   }
   else if(category.equals("Bottoms")) {
    newItem = new Bottoms(selectedType, selectedColour);
   }
   else if(category.equals("Top")) {
    newItem = new Top(selectedType, selectedColour);
   }
   else if(category.equals("Dresses")){
      newItem = new Dress(selectedType, selectedColour);
   }
    else if(category.equals("Jackets")){
      newItem = new Jacket(selectedType, selectedColour);
   }
   else {
    newItem = new ClothingItem(category, selectedType, selectedColour);
   }

   if(wardrobe.addItem(newItem)) { //adds the item

   System.out.println(selectedColour + " " + selectedType + " added to wardrobe.");
   }
else {
    System.out.println("Your wardrobe is full. ");
}
    }
    
  
else if (option == 2) 
    {

    System.out.println("Welcome to your wardrobe. Please see below the items you currently have in your wardrobe:");
    if(wardrobe.getItemCount() == 0) { //if wardrobe has 0 items - prints empty 
        System.out.println("Your wardrobe is empty.");
    }
    else {
        wardrobe.viewItems(); //or else, view items in wardrobe
    }


}
else if (option == 3) {

if(wardrobe.getItemCount() == 0) { //checks for an empty wardrobe first
    System.out.println("Your wardrobe is empty, so there is nothing to remove");
}
else {
    System.out.println("You have selected to remove an item from your wardrobe.\nPlease see your current items:");
    wardrobe.viewItems();

    System.out.println("Enter the number of the item you would like to remove: ");
    int removeChoice = readNumber(scanner, 1, wardrobe.getItemCount());
    
    if(wardrobe.removeItem(removeChoice)) { //reads the number & removes item
        System.out.println("Item removed");
    }
    else {
        System.out.println("That number isn't in your wardrobe"); //removeItem returns false if number isn't valid
    }
}

}
else if (option == 4) {
    System.out.println("Please choose from the following occasions:\nOption 1: Casual Day\nOption 2: University\nOption 3: Night out\nOption 4: Work");
    int occasion = readNumber(scanner, 1, 4);

    int minFormality = 1; 
    int maxFormality = 1;

    if(occasion == 2) {
        minFormality = 1;
        maxFormality = 2;
    }
    else if (occasion == 3) {
        minFormality = 2;
        maxFormality = 3;
    }
    else if(occasion == 4) {
        minFormality = 2;
        maxFormality = 2;
    }
    System.out.println("Here is your suggested outfit:");

    if (wardrobe.suggestItem("Dresses", minFormality, maxFormality) == false) {
        //no dress suits the occasion, so use a top and bottoms instead
        suggestOrExplain(wardrobe, "Top", minFormality, maxFormality);
        suggestOrExplain(wardrobe, "Bottoms", minFormality, maxFormality);
    }
     suggestOrExplain(wardrobe, "Shoes", minFormality, maxFormality); 
     suggestOrExplain(wardrobe, "Jackets", minFormality, maxFormality);

     }


else if (option == 5) {
System.out.println("Thank you for using StyleMe. Goodbye!");
running = false; //loop stops and program ends
}

else {
    System.out.println("The option you have chosen is invalid");
}
    }
}
    }






