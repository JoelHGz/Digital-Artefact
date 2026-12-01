import java.util.ArrayList;
import java.util.Scanner;

public class GameLogger 
{
     static ArrayList<Game> games = new ArrayList<>(); //each item in array list has a title, rating and played status
     static ArrayList<Account> users = new ArrayList<>();

     public static void main(String[] args) 
     {
           // Create Games
          Game bloodbourne = new Game("Bloodbourne", true);
          bloodbourne.setRating(7.3);
          games.add(bloodbourne);

          Game rdr2 = new Game("Red Dead Redemption II", true);
          rdr2.setRating(9.2);
          games.add(rdr2);

          Game pragmata = new Game("Pragmata", false);
          games.add(pragmata);
          
          Admin testAdmin = new Admin("Bob", "Password");
          users.add(testAdmin);

          Admin testAdmin2 = new Admin("Kevin", "Password1");
          users.add(testAdmin2);
          System.out.println(testAdmin2.getAccountID());


          System.out.println("====================================");
          System.out.println("This a system to log and rate games!"); //welcome message
          System.out.println("====================================");

          Scanner scanner = new Scanner(System.in); //scanner creation

          System.out.println("You now have 5 choices");
        
          boolean cont = true;     //boolean representing if the user will carry on or not
          while(cont) 
          {
               printMenu(scanner);
               int choice = intCheck(scanner);         //selecting each option

               switch(choice) 
               {
                    case 1: 
                    editGame(scanner);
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

     public static void editGame(Scanner scanner)
     {
          System.out.println("Here you can add or edit a game in list");
          System.out.println("Would you like to add, edit or delete a game?");
          String userResponse = scanner.nextLine().toLowerCase();
          
          if (userResponse.toLowerCase().equals("add"))
          {
          System.out.println("What game would you like to add?");
          String gameName = scanner.nextLine(); //user input is stored as the new game title
          
          System.out.println("Have you played this game yet? (Yes/No)");
          String havePlayed = scanner.nextLine().toLowerCase();
          while (!"Yes".toLowerCase().equals(havePlayed) && !"No".toLowerCase().equals(havePlayed)) //keeps asking until the user gives a valid answer
          {
               System.out.println("Invalid entry, please answer again");
               System.out.println("Have you played this game yet? (Yes/No)");
               havePlayed = scanner.nextLine().toLowerCase();
          }
          boolean hasPlayed = havePlayed.equals("yes"); //sets boolean to true if yes, false if no
          games.add(new Game(gameName, hasPlayed)); //adds values to game object
          
          System.out.println("Game added successfully!");
          }
          else if (userResponse.toLowerCase().equals("edit"))
          {
               for (int i = 0; i < games.size(); i++) //loops through each item in the games list
          {
               System.out.println((i+1) + ". " + games.get(i)); //displays the game title at the current list position
          }

          System.out.println("Which game would you like to edit (select using its number)");
         int gameToEdit = intCheck(scanner);

          System.out.println("What would you like to change");
          String changeResponse = scanner.nextLine();

          if (userResponse.toLowerCase().equals("title"))
          {
               
          }
          }
          else if (userResponse.toLowerCase().equals("delete"))
          {
               for (int i = 0; i < games.size(); i++) //loops through each item in the games list
          {
               System.out.println((i+1) + ". " + games.get(i)); //displays the game title at the current list position
          }

          System.out.println("Which game would you like to delete (select using its number)");
          int gameToDelete = intCheck(scanner);
          games.remove(gameToDelete - 1); 
          System.out.println("Successfully deleted!");
          }
     }

     public static void viewLog(Scanner scanner)
     {
         if (games.isEmpty())
         {
          System.out.println("No games logged yet!");
          return;
         }


          System.out.println("Games you have logged:");
          for (int i = 0; i < games.size(); i++) //loops through each item in the games list
          {
               System.out.println((i+1) + ". " + games.get(i)); //displays the game title at the current list position
          }
          
          System.out.println("Would you like to add a rating? (Yes/No)");
          String addRating = scanner.nextLine().toLowerCase();

          if (addRating.toLowerCase().equals("yes")) //if the user wants to rate a game, they can do so here
          {
               System.out.println("Pick a game using its' number to add a rating");
               int choice = intCheck(scanner) - 1; //converts the menu number back to the matching list index
               while (choice < 0 || choice >= games.size())
               {
                    System.out.println("This game does not exist, please select again");
                    choice = intCheck(scanner) - 1; //asks the user to choose again if the index is invalid
               }
               
          Game selected = games.get(choice); //variable representing seletced game

          if (selected.isPlayed())
          {
               System.out.println("Please enter a rating out of 10 for " + selected.getTitle());
               double rating = scanner.nextDouble();
               scanner.nextLine();

               while (rating < 0 || rating > 10)
               {
                    System.out.println("Please enter a rating between 0 and 10!");
                    rating = doubleCheck(scanner);
               }
               selected.setRating(rating);
               System.out.println("You have rated " + selected.getTitle() + " " + selected.getRating() + "/10!" );
          
          } else
          {
               System.out.println("You cannot rate a game you have not played!");
          }
          
          
          
          } 
     }

     public static void searchGames(Scanner scanner)
     {
          System.out.println("Please search for a game");

          String userSearch = scanner.nextLine();
          boolean foundGame = false;
          System.out.println("Games matching your search:");
          for (int i = 0; i < games.size(); i++)
          {
              if (games.get(i).getTitle().toLowerCase().contains(userSearch.toLowerCase())) //checks if the user input appears anywhere in a saved game title
              {
               System.out.println(games.get(i)); //prints any games that match the user's search
               foundGame = true;
              }
              
          }
          if (!foundGame)
          {
               System.out.println("No games found containing " + userSearch + "!");
          }

          System.out.println(" ");
     }

     public static void showStats(Scanner scanner)
     {
          System.out.println("These are your stats for your games");
          System.out.println("You have logged a total of " + games.size() + " game(s) so far!"); //shows how many games are currently stored in the list
          
          int playedCount = 0;
          double ratingTotal = 0;
          int ratedCount = 0;

          for (int i = 0; i < games.size(); i++)
          {
               if (games.get(i).isPlayed())
               {
                    playedCount ++;
               }
          if (games.get(i).isRated())
          {
               ratingTotal += games.get(i).getRating();
               ratedCount++;
          }
          }
          System.out.println("You have played " + playedCount + " games " + "out of " + games.size() + " you have logged." );
          
          if (ratedCount > 0) //amkes sure not / by 0 (no error)
          {
               System.out.println("Your average rating for your played games is " + (ratingTotal/ratedCount) + "/10");
          }
     }

     public static void printMenu(Scanner scanner)
     {
          System.out.println("Please select 1-5");
          System.out.println("Option 1: Add or edit a game");
          System.out.println("Option 2: View log");
          System.out.println("Option 3: Search for a game and its stats");
          System.out.println("Option 4: Stats for your games");
          System.out.println("Option 5: Quit");  //options given for user to choose from
     }

     public static int intCheck(Scanner scanner) //method that checks if a value is an integer
     {
          while (true) 
          { 
               try
               {
                    return Integer.parseInt(scanner.nextLine());
               }
               catch (NumberFormatException e)
               {
                    System.out.println("Please enter a whole number!");
               }
          }
     }

      public static double doubleCheck(Scanner scanner) //method to check if value is double
     {
          while (true)
          {
               try
               {
                    return Double.parseDouble(scanner.nextLine());
               }
               catch (NumberFormatException e)
               {
                    System.out.println("Please enter a valid numerical rating!");
               }
          }
     }


}
