import java.util.Random;
import java.util.Scanner;

public class Dice{
    public static void main(String[] args){

        Scanner scanner =new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter the number of dice to be rolled: ");
        int numberOfDice = scanner.nextInt();
    

            if (numberOfDice > 0){
             for(int i=0; i < numberOfDice; i++){
                int roll = random.nextInt(1,7);
                System.out.println("You have Rolled: " + roll);
                printDice(roll);
                }
            }  
            else{
            System.out.println("Error: Number of dice must be greater than zero.");
            }
    
}
static void printDice(int roll){
        String dice1 = """
                   ------- 
                  |       |
                  |   O   |
                  |       |
                   -------    """;   

         String dice2 = """
                   ------- 
                  | O     |
                  |       |
                  |    O  |
                   -------    """; 

        String dice3 = """
                   ------- 
                  | O     |
                  |   O   |
                  |     O |
                   -------    """; 

        String dice4 = """
                   ------- 
                  | O   O |
                  |       |
                  | O   O |
                   -------    """;      
        String dice5 = """
                   ------- 
                  | O   O |
                  |   O   |
                  | O   O |
                   -------    """;     
        String dice6 = """
                   ------- 
                  | O   O |
                  | O   O |
                  | O   O |
                   -------    """; 
        
        switch(roll){
            case 1 -> System.out.println(dice1);
            case 2 -> System.out.println(dice2);
            case 3 -> System.out.println(dice3);
            case 4 -> System.out.println(dice4);
            case 5 -> System.out.println(dice5);
            case 6 -> System.out.println(dice6);
        }
    }                   
}