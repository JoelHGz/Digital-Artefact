import java.util.Scanner;
public class GameLogger 
{
     static String[] games = new String[100]; //creates games array for games to be stored in
     static int gameCount = 0; //count of games
     public static void main(String[] args) 
     {
          System.out.println("This a system to log and rate games!"); //welcome message

          Scanner scanner = new Scanner(System.in); //scanner creation

          System.out.println("You now have 4 choices");
          System.out.println("Option 1: Add game");
          System.out.println("Option 2: View log");
          System.out.println("Option 3: Search");
          System.out.println("Option 4: Stats");  //options given for user to choose from
        
          boolean cont = true;     //boolean representing if the user will carry on or not
          while(cont) 
          {
               System.out.println("Please select 1-4");
               int choice = scanner.nextInt();         //selecting each option
               scanner.nextLine();

               switch(choice) 
               {
                    case 1: 
                    addGame(scanner);
                    String userResponse = scanner.nextLine();
                    if (userResponse.equals("N"))
                    {
                         cont = false;
                         System.out.println("Goodbye!");
                    }
                    break;
                    case 2:
                    viewLog();
                    userResponse = scanner.nextLine();
                    if (userResponse.equals("N"))
                    {
                         cont = false;
                         System.out.println("Goodbye!");
                    }
                    break;
                    case 3:
                    searchGames();
                    userResponse = scanner.nextLine();
                    if (userResponse.equals("N"))
                    {
                         cont = false;
                         System.out.println("Goodbye!");
                    }
                    break;
                    case 4:
                    showStats();
                    userResponse = scanner.nextLine();
                    if (userResponse.equals("N"))
                    {
                         cont = false;
                         System.out.println("Goodbye!");
                    }
                    break;
                    default: System.out.println("Option does not exist, please select again"); //if choice not in scope gives another option
            
               }
        
        
          }
     }

     public static void addGame(Scanner scanner)
     {
          System.out.println("Here you can add a game to the list");
          System.out.println("What game would you like to add?");
          games[gameCount] = scanner.nextLine(); //User input is added into the array
          gameCount++; //User input is placed in next available slot
          System.out.println("Game added successfully!");
          System.out.println("Do you want to continue (Y/N)");
     }

     public static void viewLog()
     {
          System.out.println(games);
          System.out.println("Do you want to continue (Y/N)");
     }

     public static void searchGames()
     {
          System.out.println("");
          System.out.println("Do you want to continue (Y/N)");
     }

     public static void showStats()
     {
          System.out.println("");
          System.out.println("Do you want to continue (Y/N)");
     }








}
