import java.util.*;
public class CalculatorDemo{

   
  
  //initialize scanner
   static Scanner keyboard = new Scanner(System.in);
   
   //initialize variables
   static int num1;
   static int num2;
   static double divNum1;
   static double divNum2;
   static int menuChoice;
   static char operation;
 
    //method to display the menu
   public static void displayMenu(){
   System.out.println("Welcome to the calculator!");
   System.out.println("--------------------------");
   System.out.println("Menu");
   System.out.println("Please pick an operation(1-4):");
   System.out.println("1.Addition");
   System.out.println("2.Subtraction");
   System.out.println("3.Multiplication");
   System.out.println("4.Division");
   System.out.print("Choice: ");
  }
  //method to gather menu input
  public static int gatherMenuInput(){
  int menuChoicePreValidation = keyboard.nextInt();
      if(menuChoicePreValidation >= 5 || menuChoicePreValidation <= 0){
      System.out.print("Invalid choice.");
      //If input is invalid, recursively call gatherMenuInput()
      System.out.print("Please choose 1-4: ");
      return gatherMenuInput();
      }else{
      menuChoice = menuChoicePreValidation;
      }
      return menuChoice;
   }
   
   //methods to gather number fields
   public static int gatherNum1(){
   System.out.print("First number: ");
   num1 = keyboard.nextInt();
   return num1;
   }
   
   public static int gatherNum2(){
   System.out.print("Second number: ");
   num2 = keyboard.nextInt();
   return num2;
   }
   
   public static double gatherdivNum1(){
   System.out.print("First number to divide: ");
   divNum1 = keyboard.nextDouble();
   return divNum1;
   }
   
   public static double gatherdivNum2(){
   System.out.print("Second number to divide: ");
   divNum2 = keyboard.nextDouble();
   return divNum2;
   }
   
   //method for getting operation
   public static char gatherOperation(int menuChoice){
   if(menuChoice == 1){
   operation = '+';
   }else if(menuChoice == 2){
   operation = '-';
   }else if(menuChoice == 3){
   operation = '*';
   }else{ //operation was division(4)
   operation = '/';
   }
   return operation;
   }


//main method
public static void main(String[] args){

   //create Calculator object
   Calculator calc = new Calculator();
 
   //call display menu method
   displayMenu();
   
   //call gatherMenuInput method 
   int userChoice = gatherMenuInput();
   
   //call gatherOperation method
   gatherOperation(userChoice);
   
   //main logic
   
   //if choice = 1(add) pass methods for getting num1 and num2 to calc.add
   if(menuChoice ==1){
   //use calculator add method
   int sum = calc.add(gatherNum1(),gatherNum2());
   System.out.print(sum);
   }
   
   //if choice = 2(subtract) pass methods for getting num1 and num2 to calc.subtract
   if(menuChoice ==2){
   //use calculator subtract method
   int difference = calc.subtract(gatherNum1(), gatherNum2());
   System.out.println(difference);
   }
   
   //if choice = 3 (multiplication) pass methods for getting num1 and num2 to calc.muliply
   if(menuChoice == 3){
   //use calculator multiply method
   int product = calc.multiply(gatherNum1(), gatherNum2());
   System.out.println(product);
   }
   
   //if choice == 4 (division) pass methods for getting divNum1 and divNum2 to calc.divide
   if(menuChoice == 4){
   //use calculator divide method
   double quotient = calc.divide(gatherdivNum1(),gatherdivNum2());
   System.out.println(quotient);
   }
   
   
   


}
}