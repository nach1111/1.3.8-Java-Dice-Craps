import java.util.Scanner; //1.2.9 Scanner, creating the scanner class which is telling Java where to find it

public class NachikethJavaCraps {
    public static void main(String[] args) { //Static: makes it so that the main belongs to the class and not to an object
        
        // TODO 1: Object Creation 
        // Instantiate a new Scanner object named 'input' to read from System.in
        Scanner input = new Scanner(System.in); // Scanner creation from 1.2.9 being used to get input from the user 
        // also represents 1.2.2, because new Scanner is calling the constructor with System.in being the argument 
        boolean keepPlaying = true; 
        System.out.println("🎲 Welcome to Street Craps! 🎲"); //1.2.6 strings, where the text within the quotations is a string literal 
        
        // Main game loop
        while (keepPlaying) {
            System.out.println("\n--- NEW ROUND ---");
            System.out.println("Press Enter to roll the Come Out roll...");
            input.nextLine(); //nextLine: reads entire text written until the user to press enter, and doesn't store result
            
            // TODO 2: Static Math Class
            // Use Math.random() to simulate rolling two 6-sided dice.
            // Remember Math.random() returns a double from 0.0 to 0.999... 
            // You must cast it to an (int) and shift the range to 1-6.
            int die1 = (int)(Math.random() * 6) +1; 
            int die2 = (int)(Math.random() * 6) +1;  //Math.random syntax 1.2.8 using Math.random to simulate two dice being rolled 
            int comeOutRoll = die1 + die2; 

            System.out.println("You rolled a " + comeOutRoll);  //this is showing 1.2.6 because it is showing string concatenation to display
                                                                // the come out roll for the player 
            // TODO 3: If / Else If Statements
            // Write the logic to check for a Pass (7 or 11) or a Crap (2, 3, or 12)
            if (comeOutRoll == 7 || comeOutRoll == 11) {
                System.out.println("Pass! You win the come out roll!");
            } 
            else if (comeOutRoll == 2 || comeOutRoll == 3 || comeOutRoll == 12) {
                System.out.println("Craps! You lose.");
            } 
            else {
                // If it's not a win or loss, it becomes the Point
                int point = comeOutRoll;
                System.out.println("The Point is now: " + point);
                
                int currentRoll = 0;
                
                // TODO 4: De Morgan's Law
                // Write a while loop condition that continues rolling as long as:
                // currentRoll is NOT the point AND currentRoll is NOT 7.
                // HINT: Use De Morgan's Law format: !(a || b) instead of (!a && !b)
                boolean dcondition = !(currentRoll == point || currentRoll == 7);//Treat this as an if statement //DeMorgan 
                while (dcondition) {
                    System.out.println("Press Enter to roll for the point...");
                    input.nextLine(); 
                    
                    die1 = (int)(Math.random() * 6) + 1;
                    die2 = (int)(Math.random() * 6) + 1;
                    currentRoll = die1 + die2;
                    
                    System.out.println("You rolled a " + currentRoll);
                    dcondition = !(currentRoll == point || currentRoll == 7); 
                }
                
                // Check why the loop stopped to determine win or loss
                if (currentRoll == point) {
                    System.out.println("You hit the point! You win!");
                } else {
                    System.out.println("7 Out! You lose.");
                }
            }
            
            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = input.nextLine();
            
            // TODO 5: String .equals() method
            // We cannot use == to compare Strings in Java because they are Objects.
            // Update the condition below to check if 'response' equals "yes".
            if (response.equalsIgnoreCase("yes")) { // the equalsIgnoreCase is a string method (1.2.7) and is comparing the two strings 
                keepPlaying = true;                 //line 75 also describes 1.2.4 for parameters, where "yes" is the argument being sent into the method
            } else {
                keepPlaying = false;
                System.out.println("Thanks for playing!");
            }
        }
        
        input.close();
    }
}
