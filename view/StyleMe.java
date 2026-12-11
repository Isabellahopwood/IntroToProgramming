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

    
    public static void displayWelcome() { 

        
         System.out.println("Hello and welcome to StyleMe!\nStyleMe is a personal wardrobe assistant which will allow you to enter clothing items of your choice, select an occasion and receive a suggested outfit for the occasion! ");

    }
    
    public static void displayMenu() { 

         System.out.println("Please select an option of your choice to proceed:");

        System.out.println("Option 1: Add a clothing item to your wardrobe\nOption 2: View your wardrobe\nOption 3: Remove an item from your wardrobe\nOption 4: Choose an occasion\nOption 5: Exit");
    }

    //Prints a numbered list of colours, allowing the user to pick one
    //Returns the chosen colour 
    public static String chooseColour(Scanner scanner, String[] colours) 
    { 
        System.out.println("Please select a colour");
        for(int i = 0; i <colours.length; i++) { 
            System.out.println((i+1) + ": " + colours[i]);
        
        }

        int colourChoice = readValidNumber (scanner, 1, colours.length);

        return colours[colourChoice - 1]; //The menu starts at 1, whereas the array starts at 0 so it has to be converted to correct position 
    }


    //Prints a numbered list of clothing types
    //Returns the chosen clothing type
    public static String chooseType(Scanner scanner, String[] types) { 
        System.out.println("Please select a type"); //parameters allow the method to receive Strings
        for (int i = 0; i < types.length; i++) { 
            System.out.println((i + 1) + ": " + types[i]);
        }
        int typeChoice = readValidNumber(scanner, 1, types.length);

        return types[typeChoice - 1]; //The menu starts at 1, aray starts at 0 
    }

// Checks the user input is a whole number, to avoid the program crashing
// Keeps asking until the user enters a valid number between the min and max requirements 
//min and max requirements allow the same method to work for every option 
public static int readValidNumber (Scanner scanner, int min, int max) {
    int choice = 0;
    boolean valid = false;

    while(!valid){  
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


    //Asks the wardrobe for an item that is suitable for the occasion based on formality 
    //If there are no items that fit the occasion, it will print no suitable items
    public static void suggestSuitability(Wardrobe wardrobe, String category, int minFormality, int maxFormality) { 
        if(wardrobe.suggestItem(category, minFormality, maxFormality) == false) { 
            System.out.println("No suitable " + category + " in your wardrobe"); 
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        Wardrobe wardrobe = new Wardrobe(); 

        displayWelcome(); 

        //Arrays of clothing types and colours 
         String [] tops = {"T-Shirt" , "Crop Top" , "Blouse"}; 
         String [] bottoms = {"Trousers" , "Jeans" , "Shorts"}; 
         String [] colours = {"Black", "White", "Pink", "Yellow", "Brown", "Red"};
         String [] shoes = {"Trainers", "Heels", "Boots"};
         String [] dresses = {"Mini Dress", "Midi Dress", "Maxi Dress"};
         String [] jackets = {"Puffer Coat", "Trench Coat", "Leather Jacket"};

       
        boolean running = true; //controls the menu loop
         while(running) { //continues to display the menu until the user exits the program 
         displayMenu(); 

        int option = readValidNumber(scanner, 1, 5);
        System.out.println("You selected: " + option);
        
       
    
    if (option == 1) {

     System.out.println(" You have chosen to add an item of clothing to your wardrobe.\nPlease select a clothing category:\n1: Tops\n2: Bottoms\n3: Shoes\n4: Dresses\n5: Jackets & coats");

      int response = readValidNumber(scanner, 1, 5);

      String category;
      String[] types;
    //Selects the category and the list of item types based on the users choice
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
   //Creates a new ClothingItem based on the users choice
   //Adds the item to wardrobe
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
    else {
      newItem = new Jacket(selectedType, selectedColour);
   }

   if(wardrobe.addItem(newItem)) { 

   System.out.println(selectedColour + " " + selectedType + " added to wardrobe.");
   }
else {
    System.out.println("Your wardrobe is full. ");
}
    }
    
else if (option == 2) 
    {
    //Checks if the wardrobe is empty and prints out message to tell the user there are no items in the wardrobe
    // If the wardrobe has items in it, it will allow the user to view
    System.out.println("Welcome to your wardrobe. Please see below the items you currently have in your wardrobe:");
    if(wardrobe.getItemAmount() == 0) { 
        System.out.println("Your wardrobe is empty.");
    }
    else {
        wardrobe.viewItems(); 
    }


}
else if (option == 3) {
//Checks for an empty wardrobe and prints that theres nothing to remove
//Allows user to view items in wardrobe and remove their choice
if(wardrobe.getItemAmount() == 0) { 
    System.out.println("Your wardrobe is empty, so there is nothing to remove");
}
else {
    System.out.println("You have selected to remove an item from your wardrobe.\nPlease see your current items:");
    wardrobe.viewItems();

    System.out.println("Enter the number of the item you would like to remove: ");
    int removeChoice = readValidNumber(scanner, 1, wardrobe.getItemAmount());
    
    wardrobe.removeItem(removeChoice);
    System.out.println("Item removed");
    }
    
}
 //Allows user to choose from the different occasions 
 //Sets the min and max formality for each occasion 
 //Asks the wardrobe for a suitable item based on formality  
 
else if (option == 4) {
    System.out.println("Please choose from the following occasions:\nOption 1: Casual Day\nOption 2: University\nOption 3: Night out\nOption 4: Work");
    int occasion = readValidNumber(scanner, 1, 4);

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
        //checks for a suitable dress for the occasion 
        //Prints the dress if found and skips the top and bottoms
        //If dress returns false, it will print top and bottoms 
        suggestSuitability(wardrobe, "Top", minFormality, maxFormality);
        suggestSuitability(wardrobe, "Bottoms", minFormality, maxFormality);
    }
     suggestSuitability(wardrobe, "Shoes", minFormality, maxFormality); 
     suggestSuitability(wardrobe, "Jackets", minFormality, maxFormality);

     }


else if (option == 5) {
System.out.println("Thank you for using StyleMe. Goodbye!");
running = false; //loop stops and program ends
}


    }
}
    }






