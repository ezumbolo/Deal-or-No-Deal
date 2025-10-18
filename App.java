import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        //Array for the values of the cases
        int[] values = {1, 2, 5, 10, 25, 50, 75, 100,
                           200, 300, 400, 500, 750, 1000,
                           5000, 10000, 25000, 50000, 75000,
                           100000, 200000, 300000, 400000,
                           500000, 750000, 1000000};

        //Array for the 26 cases
        int[] cases = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 
                   13, 14, 15, 16, 17, 18, 19, 20, 21, 22,
                   23, 24, 25, 26};      

                
    System.out.println("Choose a case from 1-26");
    int chosenCase = sc.nextInt();

    int remainingCases = 26;

    //makes it so the case chosen is actually accurate as arrays start at 0, not 1
    int chosenValue = values[chosenCase - 1];   
    
    System.out.println("You chose case #" + chosenCase);

    //This blacklist makes it so once you select a case or eliminate a case, you cant do it again
    List<Integer> blacklist = new ArrayList<Integer>();
            blacklist.add(chosenCase);

            int decision; //Declares the decision variable once so I can reuse it later (cause before it was only offering the user a deal or no deal once and then it auto made a decision for them...)
            
            //First for loop, this one lets the user eliminate 6 cases and each case gets added to the blacklist (This repeats with a new loop for 5 cases, 4, 3, 2, 1, 1, 1)
            for(int i = 0; i < 6; i++){

            
            System.out.println("Choose a case to eliminate.");
            int firstChoose = sc.nextInt();
            int chosenValueOne = values[firstChoose - 1];  
            if(blacklist.contains(firstChoose)){
                System.out.println("You have already selected this case, please select another one: ");
                i--;
            }
            else{
                blacklist.add(firstChoose);
                remainingCases--;
                values[firstChoose - 1] = 0;
                System.out.println("You have eliminated case #" + firstChoose  + ". It has a value of: " + chosenValueOne);
            }


        }
        //This section handles the banker's offer. It gives the user an amount determined in a function further down and it askes the user to accept or decline the deal
        //Based on what the user does, the code will stop or go to the next loop (This will repeat after each for loop so I will not comment each time)
            double offer = bankerOffer(values, blacklist);

                System.out.println("\nThe Banker offers you: $" + offer);
                System.out.println("Deal or No Deal? (Enter 1 for Deal, 2 for No Deal)");

            decision = sc.nextInt();

            if (decision == 1) {
                System.out.println("You accepted the deal for $" + offer);
                System.out.println("Your original case contained: $" + chosenValue);

            if (offer > chosenValue){
                System.out.println("Good deal! You won more than your case value. :D ");
            }

            else{
                System.out.println("Bad deal! You could've had more. D: ");
             
            }
                return; //ends the code if the deal is accepted
        }
            System.out.println("You chose No Deal! Let's continue: ");


        //Eliminate 5 Cases
        for(int i = 0; i < 5; i++){

            System.out.println("Choose a case to eliminate.");
            int firstChoose = sc.nextInt();
            int chosenValueOne = values[firstChoose - 1];  
            if(blacklist.contains(firstChoose )){
                System.out.println("You have already selected this case, please select another one: ");
                i--;
            }
            else{
                blacklist.add(firstChoose);
                remainingCases--;
                values[firstChoose - 1] = 0;
                System.out.println("You have eliminated case #" + firstChoose  + ". It has a value of: " + chosenValueOne);
            }


        }
            offer = bankerOffer(values, blacklist);
                System.out.println("\nThe Banker offers you: $" + offer);
                System.out.println("Deal or No Deal? (Enter 1 for Deal, 2 for No Deal)");

            decision = sc.nextInt();

            if (decision == 1) {
                System.out.println("You accepted the deal for $" + offer);
                System.out.println("Your original case contained: $" + chosenValue);

            if (offer > chosenValue){
                System.out.println("Good deal! You won more than your case value. :D ");
            }

            else{
                System.out.println("Bad deal! You could've had more. D: ");
                
            }
                return;
        }
            System.out.println("You chose No Deal! Let's continue: ");


        //Eliminate 4 Cases
        for(int i = 0; i < 4; i++){

            
            System.out.println("Choose a case to eliminate.");
            int firstChoose = sc.nextInt();
            int chosenValueOne = values[firstChoose - 1];  
            if(blacklist.contains(firstChoose )){
                System.out.println("You have already selected this case, please select another one: ");
                i--;
            }
            else{
                blacklist.add(firstChoose);
                remainingCases--;
                values[firstChoose - 1] = 0;
                System.out.println("You have eliminated case #" + firstChoose  + ". It has a value of: " + chosenValueOne);
            }


        }
            offer = bankerOffer(values, blacklist);
                System.out.println("\nThe Banker offers you: $" + offer);
                System.out.println("Deal or No Deal? (Enter 1 for Deal, 2 for No Deal)");

                decision = sc.nextInt();

            if (decision == 1) {
                System.out.println("You accepted the deal for $" + offer);
                System.out.println("Your original case contained: $" + chosenValue);

            if (offer > chosenValue){
                System.out.println("Good deal! You won more than your case value. :D ");
            }

            else{
                System.out.println("Bad deal! You could've had more. D: ");
                
            }
                return;
        }
            System.out.println("You chose No Deal! Let's continue: ");


        //Eliminate 3 Cases
        for(int i = 0; i < 3; i++){

            
            System.out.println("Choose a case to eliminate.");
            int firstChoose = sc.nextInt();
            int chosenValueOne = values[firstChoose - 1];  
            if(blacklist.contains(firstChoose )){
                System.out.println("You have already selected this case, please select another one: ");
                i--;
            }
            else{
                blacklist.add(firstChoose);
                remainingCases--;
                values[firstChoose - 1] = 0;
                System.out.println("You have eliminated case #" + firstChoose  + ". It has a value of: " + chosenValueOne);
            }


        }
            offer = bankerOffer(values, blacklist);
                System.out.println("\nThe Banker offers you: $" + offer);
                System.out.println("Deal or No Deal? (Enter 1 for Deal, 2 for No Deal)");

                decision = sc.nextInt();

            if (decision == 1) {
                System.out.println("You accepted the deal for $" + offer);
                System.out.println("Your original case contained: $" + chosenValue);

            if (offer > chosenValue){
                System.out.println("Good deal! You won more than your case value. :D ");
            }

            else{
                System.out.println("Bad deal! You could've had more. D: ");
               
            }
                return;
        }
            System.out.println("You chose No Deal! Let's continue: ");


        //Eliminate 2 Cases
        for(int i = 0; i < 2; i++){

            System.out.println("Choose a case to eliminate.");
            int firstChoose = sc.nextInt();
            int chosenValueOne = values[firstChoose - 1];  
            if(blacklist.contains(firstChoose )){
                System.out.println("You have already selected this case, please select another one: ");
                i--;
            }
            else{
                blacklist.add(firstChoose);
                remainingCases--;
                values[firstChoose - 1] = 0;
                System.out.println("You have eliminated case #" + firstChoose  + ". It has a value of: " + chosenValueOne);
            }


        }
            offer = bankerOffer(values, blacklist);
                System.out.println("\nThe Banker offers you: $" + offer);
                System.out.println("Deal or No Deal? (Enter 1 for Deal, 2 for No Deal)");

                decision = sc.nextInt();

            if (decision == 1) {
                System.out.println("You accepted the deal for $" + offer);
                System.out.println("Your original case contained: $" + chosenValue);

            if (offer > chosenValue){
                System.out.println("Good deal! You won more than your case value. :D ");
            }

            else{
                System.out.println("Bad deal! You could've had more. D: ");
               
            }
                return;
        }
            System.out.println("You chose No Deal! Let's continue: ");


        //Eliminate 1 Case
        for(int i = 0; i < 1; i++){

            System.out.println("Choose a case to eliminate.");
            int firstChoose = sc.nextInt();
            int chosenValueOne = values[firstChoose - 1];  
            if(blacklist.contains(firstChoose )){
                System.out.println("You have already selected this case, please select another one: ");
                i--;
            }
            else{
                blacklist.add(firstChoose);
                remainingCases--;
                values[firstChoose - 1] = 0;
                System.out.println("You have eliminated case #" + firstChoose  + ". It has a value of: " + chosenValueOne);
            }


        }
        offer = bankerOffer(values, blacklist);
                System.out.println("\nThe Banker offers you: $" + offer);
                System.out.println("Deal or No Deal? (Enter 1 for Deal, 2 for No Deal)");

                decision = sc.nextInt();

            if (decision == 1) {
                System.out.println("You accepted the deal for $" + offer);
                System.out.println("Your original case contained: $" + chosenValue);

            if (offer > chosenValue){
                System.out.println("Good deal! You won more than your case value. :D ");
            }
            else{
                System.out.println("Bad deal! You could've had more. D: ");
            }
                return;
        }
            System.out.println("You chose No Deal! Let's continue: ");


        //Eliminate 1 Case
        for(int i = 0; i < 1; i++){

            System.out.println("Choose a case to eliminate.");
            int firstChoose = sc.nextInt();
            int chosenValueOne = values[firstChoose - 1];  
            if(blacklist.contains(firstChoose )){
                System.out.println("You have already selected this case, please select another one: ");
                i--;
            }
            else{
                blacklist.add(firstChoose);
                remainingCases--;
                values[firstChoose - 1] = 0;
                System.out.println("You have eliminated case #" + firstChoose  + ". It has a value of: " + chosenValueOne);
            }


        }
        offer = bankerOffer(values, blacklist);
                System.out.println("\nThe Banker offers you: $" + offer);
                System.out.println("Deal or No Deal? (Enter 1 for Deal, 2 for No Deal)");

                decision = sc.nextInt();

            if (decision == 1) {
                System.out.println("You accepted the deal for $" + offer);
                System.out.println("Your original case contained: $" + chosenValue);

            if (offer > chosenValue){
                System.out.println("Good deal! You won more than your case value. :D ");
            }

            else{
                System.out.println("Bad deal! You could've had more. D: ");
            }
                return;
        }
            System.out.println("You chose No Deal! Let's continue: ");


        //Eliminate 1 Case
        for(int i = 0; i < 1; i++){

            System.out.println("Choose a case to eliminate.");
            int firstChoose = sc.nextInt();
            int chosenValueOne = values[firstChoose - 1];  
            if(blacklist.contains(firstChoose )){
                System.out.println("You have already selected this case, please select another one: ");
                i--;
            }
            else{
                blacklist.add(firstChoose);
                remainingCases--;
                values[firstChoose - 1] = 0;
                System.out.println("You have eliminated case #" + firstChoose  + ". It has a value of: " + chosenValueOne);
            }


        }
            offer = bankerOffer(values, blacklist);
                System.out.println("\nThe Banker offers you: $" + offer);
                System.out.println("Deal or No Deal? (Enter 1 for Deal, 2 for No Deal)");

                decision = sc.nextInt();

            if (decision == 1) {
                System.out.println("You accepted the deal for $" + offer);
                System.out.println("Your original case contained: $" + chosenValue);

            if (offer > chosenValue){
                System.out.println("Good deal! You won more than your case value. :D ");
            }

            else{
                System.out.println("Bad deal! You could've had more. D: ");
            }
                return;
        }
            System.out.println("You chose No Deal! Let's continue: ");

            }


    //This function is for the banker's offer. It will calculate the average value based on what has been eliminated. It also checks to make sure the cases aren't in the blacklist
    public static int bankerOffer(int[] values, List<Integer> blacklist) {
            int sum = 0;
            int count = 0;

            for (int i = 0; i < values.length; i++) {
                if (!blacklist.contains(i + 1) && values[i] != 0) { //Checks if the current case is not in the blacklist and will return true if it is not in the blacklist
                    sum += values[i];
                    count++;
        }
    }

            if (count == 0) return 0; //Avoids dividing by zero
                return sum / count; //Returns the average value as the banker's offer
}
     
    }
