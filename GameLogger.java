import java.util.Scanner;
public class GameLogger 
{
     static String[] games = new String[100]; //creates games array for games to be stored in
     static int gameCount = 0; //count of games

     static double[] ratings = new double[100]; //creates ratings array for ratings to be stored in, parallel to games
     static int ratingCount = 0;

     static boolean[] played = new boolean[100]; //creates ratings array for if a game has been played or not to be stored in, parallel to games
     static int playedCount = 0;

     public static void main(String[] args) 
     {
          System.out.println("====================================");
          System.out.println("This a system to log and rate games!"); //welcome message
          System.out.println("====================================");

          Scanner scanner = new Scanner(System.in); //scanner creation

          System.out.println("You now have 4 choices");
          System.out.println("Option 1: Add game");
          System.out.println("Option 2: View log");
          System.out.println("Option 3: Search for a game and its status");
          System.out.println("Option 4: Stats for your games");
          System.out.println("Option 5: Quit");  //options given for user to choose from
        
          boolean cont = true;     //boolean representing if the user will carry on or not
          while(cont) 
          {
               System.out.println("Please select 1-5");
               int choice = scanner.nextInt();         //selecting each option
               scanner.nextLine();

               switch(choice) 
               {
                    case 1: 
                    addGame(scanner);
                    break;     
                    
                    case 2:
                    viewLog(scanner);
                    break;
                    
                    case 3:
                    searchGames(scanner);
                    break;

                    case 4:
                    showStats(scanner);
                    break;
                    
                    case 5:
                    System.out.println("Goodbye!");
                    return;
          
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

          System.out.println("Have you played this game yet? (Y/N)");
          String havePlayed = scanner.nextLine();
          
          if (havePlayed.equals("N"))
          {
             played[playedCount] = false; //if user answers N, Played becomes false
             playedCount++;  //Played true/false is placed in next available slot
          } else if (havePlayed.equals("Y"))
               {
                    played[playedCount] = true; 
                    playedCount++; 
               } else 
                    {
                         while (!"Y".equals(havePlayed) && !"N".equals(havePlayed)) //makes user enter until answer is Y or N
                         {
                         System.out.println("Invalid entry, please answer again");
                         System.out.println("Have you played this game yet? (Y/N)");
                         havePlayed = scanner.nextLine();
                         }
                    }

          
     }

     public static void viewLog(Scanner scanner)
     {
          System.out.println("Games you have logged:");
          for (int i = 0; i < gameCount; i++) //loop cycles through the count of games and if filled in array, will display
          {
               System.out.println((i+1) + ". " + games[i] ); //displays the i item in games array and adds one to the number to display from 1. onwards
               System.out.println("Played = " + played[i]); //displays the i item in played array that corresponds to i item in games array.
               System.out.println(" ");
          }
          System.out.println("Would you like to add a rating? (Y/N)");
          String addRating = scanner.nextLine();
          if (addRating.equals("Y")) //If user selects Y they can add a rating
          {
               System.out.println("Pick a game using its' number to add a rating");
               int choice = scanner.nextInt() - 1; //takes the number the user has inputted and -1 to correspond to actual position in array.
               while (choice < 0 || choice >= games.length)
               {
                    System.out.println("This game does not exist, please select again");
                    choice = scanner.nextInt() - 1; //asks user to choose again if choice doesn't exist
               }
               
               System.out.println("Please enter a rating out of 10 for " + games[choice]);
               ratings[choice] = scanner.nextDouble(); //User input gives a rating for game
               System.out.println("You have rated " + games[choice] + " " + ratings[choice] +  "/10!"); //tells the user what they have rated the game /10
          }
     }

     public static void searchGames(Scanner scanner)
     {
          System.out.println("Please search for a game");

          String userSearch = scanner.nextLine();
          boolean foundGame = false;
          System.out.println(" ");
          System.out.println("Games matching your search:");
          for (int i = 0; i < gameCount; i++)
          {
              if (games[i].toLowerCase().contains(userSearch.toLowerCase())) //checks if user input is anywhere in any item in array
              {
               System.out.println(games[i]); //outputs games matching user search
               foundGame = true;
              }
              
          }
          if (!foundGame)
          {
               System.out.println("No games found containing " + userSearch + "!");
          }
     }

     public static void showStats(Scanner scanner)
     {
          int gameCount = 0;
          for (int i = 0; i < games.length; i++) //searches through the array
          {
               if (games[i] != null ) //for each item in the array if it has something in it, game counter increases
               {
                    gameCount++;
               }
          }

          System.out.println("These are your stats for each game");
          System.out.println("You have logged a total of " + gameCount + " game so far!"); //Displays gameCount (number of items in with an entry in games array)
     }








}
