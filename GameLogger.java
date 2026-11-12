import java.util.ArrayList;
import java.util.Scanner;

public class GameLogger 
{
     static ArrayList<String> games = new ArrayList<>(); //stores each game title in a dynamic list
     static ArrayList<Double> ratings = new ArrayList<>(); //stores ratings in the same order as the games list
     static ArrayList<Boolean> played = new ArrayList<>(); //stores whether each game has been played, matching the games list

     public static void main(String[] args) 
     {
          System.out.println("====================================");
          System.out.println("This a system to log and rate games!"); //welcome message
          System.out.println("====================================");

          Scanner scanner = new Scanner(System.in); //scanner creation

          System.out.println("You now have 5 choices");
        
          boolean cont = true;     //boolean representing if the user will carry on or not
          while(cont) 
          {
               printMenu(scanner);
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
          String gameName = scanner.nextLine(); //user input is stored as the new game title
          games.add(gameName); //adds the game to the dynamic games list
          ratings.add(0.0); //keeps the rating list aligned with each game entry
          System.out.println("Game added successfully!");

          System.out.println("Have you played this game yet? (Yes/No)");
          String havePlayed = scanner.nextLine().toLowerCase();
          while (!"Yes".toLowerCase().equals(havePlayed) && !"No".toLowerCase().equals(havePlayed)) //keeps asking until the user gives a valid answer
          {
               System.out.println("Invalid entry, please answer again");
               System.out.println("Have you played this game yet? (Yes/No)");
               havePlayed = scanner.nextLine().toLowerCase();
          }

          if (havePlayed.equals("No".toLowerCase()))
          {
             played.add(false); //stores false in the matching played list slot
          }
          else
          {
             played.add(true); //stores true in the matching played list slot
          }
     }

     public static void viewLog(Scanner scanner)
     {
          System.out.println("Games you have logged:");
          for (int i = 0; i < games.size(); i++) //loops through each item in the games list
          {
               System.out.println((i+1) + ". " + games.get(i)); //displays the game title at the current list position
               if (played.get(i).equals(true))
               {
                    System.out.println("Played"); //shows the matching played status for that game
               } else if (played.get(i).equals(false))
               {
                    System.out.println("Not Played"); //shows the matching played status for that game
               }
                System.out.println(" ");
          }
          System.out.println("Would you like to add a rating? (Yes/No)");
          
          String addRating = scanner.nextLine().toLowerCase();
          if (addRating.toLowerCase().equals("yes")) //if the user wants to rate a game, they can do so here
          {
               System.out.println("Pick a game using its' number to add a rating");
               int choice = scanner.nextInt() - 1; //converts the menu number back to the matching list index
               while (choice < 0 || choice >= games.size())
               {
                    System.out.println("This game does not exist, please select again");
                    choice = scanner.nextInt() - 1; //asks the user to choose again if the index is invalid
               }
               
               if (played.get(choice) == true)
               {
               System.out.println("Please enter a rating out of 10 for " + games.get(choice));
               ratings.set(choice, scanner.nextDouble()); //stores the new rating in the same index as the selected game
               while (ratings.get(choice) > 10)
                    {
                    System.out.println("Please enter a rating between 0 and 10!");
                    ratings.set(choice, scanner.nextDouble());
                    }
               System.out.println("You have rated " + games.get(choice) + " " + ratings.get(choice) + "/10!");
               } else 
               {
                    System.out.println("You cannot rate a game you haven't played!");
               }

          }
     }

     public static void searchGames(Scanner scanner)
     {
          System.out.println("Please search for a game");

          String userSearch = scanner.nextLine();
          boolean foundGame = false;
          System.out.println(" ");
          System.out.println("Games matching your search:");
          for (int i = 0; i < games.size(); i++)
          {
              if (games.get(i).toLowerCase().contains(userSearch.toLowerCase())) //checks if the user input appears anywhere in a saved game title
              {
               System.out.println(games.get(i)); //prints any games that match the user's search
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
          System.out.println("These are your stats for your games");
          System.out.println("You have logged a total of " + games.size() + " game(s) so far!"); //shows how many games are currently stored in the list
          
          int i = 0;
          int count = 0;
          for (played.get(i); i < played.size(); i++)
          {
               if (played.get(i))
               {
                    count ++;
               }
          }
          System.out.println("You have played " + count + " games " + "out of " + games.size() + " you have logged." );
     }

     public static void printMenu(Scanner scanner)
     {
          System.out.println("Please select 1-5");
          System.out.println("Option 1: Add game");
          System.out.println("Option 2: View log");
          System.out.println("Option 3: Search for a game and its status");
          System.out.println("Option 4: Stats for your games");
          System.out.println("Option 5: Quit");  //options given for user to choose from
     }






}
