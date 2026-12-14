import java.util.ArrayList;
import java.util.Scanner;

public class GameLogger 
{
     static ArrayList<Game> games = new ArrayList<>(); //each item in array list has a title, rating and played status
     static ArrayList<Account> users = new ArrayList<>();

     public static void main(String[] args) 
     {
          Scanner scanner = new Scanner(System.in); //scanner creation

           // Create Games
          Game bloodbourne = new Game("Bloodbourne", true);
          bloodbourne.setRating(7.3);
          games.add(bloodbourne);

          Game rdr2 = new Game("Red Dead Redemption II", true);
          rdr2.setRating(9.2);
          games.add(rdr2);

          Game pragmata = new Game("Pragmata", false);
          games.add(pragmata);
          
          Admin testAdmin = new Admin("Bob", "Password", true);
          users.add(testAdmin);

          Admin testAdmin2 = new Admin("Kevin", "Password1", true);
          users.add(testAdmin2);

          BasicUser testUser = new BasicUser("Joe", "Password", false);
          users.add(testUser);
          
          login(scanner);

          
          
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
          
          if (gameName.length() > 1)
          {
               System.out.println("Please enter a valid title name");
               gameName = scanner.nextLine();
          }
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
          int gameToEdit = intCheck(scanner) -1;

          while (gameToEdit < 0 || gameToEdit >= games.size()) //asks again if the number is not in the list
          {
               System.out.println("This game does not exist, please select again");
               gameToEdit = intCheck(scanner) - 1;
          }

          System.out.println("What would you like to change?");
          String changeResponse = scanner.nextLine();

          if (changeResponse.toLowerCase().equals("title"))
          {
               System.out.println("What would you like the new title to be");
               String newtitle = scanner.nextLine();
               games.get(gameToEdit).setTitle(newtitle);
               System.out.println("Title update!");
          } else if (changeResponse.toLowerCase().equals("rating"))
               {
                    System.out.println("Please enter the new rating out of 10");
                    double newRating = doubleCheck(scanner);

                    while (newRating < 0 || newRating > 10)
                    {
                         System.out.println("Please enter a rating between 1 and 10!");
                         newRating = doubleCheck(scanner);
                    }
                    games.get(gameToEdit).setRating(newRating);
               } else 
                    {
                         System.out.println("Option does not exist, please try again");
                         changeResponse = scanner.nextLine();
                    }
          }
          else if (userResponse.toLowerCase().equals("delete"))
          {
               if (games.isEmpty()) //nothing to delete, so go back to the menu
               {
                    System.out.println("No games to delete!");
                    return;
               }

               for (int i = 0; i < games.size(); i++)
               {
                    System.out.println((i+1) + ". " + games.get(i));
               }

               System.out.println("Which game would you like to delete (select using its number)");
               int gameToDelete = intCheck(scanner) - 1;
               while (gameToDelete < 0 || gameToDelete >= games.size()) //asks again if the number is not in the list
               {
                    System.out.println("This game does not exist, please select again");
                    gameToDelete = intCheck(scanner) - 1;
               }
               games.remove(gameToDelete);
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
               double rating = doubleCheck(scanner);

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

     public static void baseUserMenu(Scanner scanner)
     {
          System.out.println("====================================");
          System.out.println("This a system to log and rate games!"); //welcome message
          System.out.println("====================================");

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

     public static void login(Scanner scanner)
     {
               System.out.println("Please enter your username");
               String username = scanner.nextLine();
               System.out.println("Please now enter your password");
               String password = scanner.nextLine();

               for (int i = 0; i < users.size(); i++)
               {
                    Account currentUser = users.get(i);

                    if (currentUser.getUsername().equals(username) && currentUser.getAccountPassword().equals(password))
                    {
                         System.out.println("Welcome " + username + "!");

                         if (currentUser.isAdmin())
                         {
                              System.out.println("You are an admin!");
                              AdminMenu(scanner);
                         } else
                              {
                                   baseUserMenu(scanner);
                              } return;
                    }
               } System.out.println("No such combination exits, please try again");
               login(scanner);
       
     }

     public static void AdminMenu(Scanner scanner)
     {
          System.out.println("=========================================");
          System.out.println("Welcome Admin, what would you like to do?"); //welcome message
          System.out.println("=========================================");

          boolean cont = true;     //boolean representing if the user will carry on or not
          while(cont) 
          {
               printAdminMenu(scanner);
               int choice = intCheck(scanner);         //selecting each option
               switch(choice) 
               {
                    case 1: 
                    addUser(scanner);
                    break;     
                    
                    case 2:
                    editUser(scanner);
                    break;

                    case 3:
                    System.out.println("Goodbye!");
                    return;
          
                    default: System.out.println("Option does not exist, please select again"); //if choice not in scope gives another option
            
               }
        
        
          }
     }

     public static void addUser(Scanner scanner)
     {
          System.out.println("Here you can add a user");
          System.out.println("Please set a username for a new user");
          String newUsername = scanner.nextLine();
           while (newUsername.length() < 3)
          {
               System.out.println("Please re-enter password, must be more than 3 or more characters!");
               newUsername = scanner.nextLine();
          }
          System.out.println("What would you like " + newUsername + "'s password to be?");
          String newPass = scanner.nextLine();
          while (newPass.length() < 8)
          {
               System.out.println("Please re-enter password, must be 8 or more characters!");
               newPass = scanner.nextLine();
          }
          
          users.add(new BasicUser(newUsername, newPass, false));

          AdminMenu(scanner);
     }

     public static void editUser(Scanner scanner)
     {
           System.out.println("Here you can edit a user");
          System.out.println("Please select the AccountID of the user you wish to edit");

           for (int i = 0; i < users.size(); i++) //loops through each item in the games list
          {
               System.out.println((i+1) + ". " + users.get(i).getUsername()); //displays the users at the current list position
          }

          System.out.println("Which user would you like to edit (select using their number)");
          int userToEdit = intCheck(scanner) - 1;

          System.out.println("What would you like to change");
          String changeResponse = scanner.nextLine();

          if (changeResponse.toLowerCase().equals("username"))
          {
               System.out.println("What would you like to change it to?");
               String newUsername = scanner.nextLine();
                while (newUsername.length() < 3)
          {
               System.out.println("Please re-enter password, must be more than 3 or more characters!");
               newUsername = scanner.nextLine();
          }
               users.get(userToEdit).setUsername(newUsername);
          } else if (changeResponse.toLowerCase().equals("password"))
          {
               System.out.println("What would you like to change it to?");
               String newPass = scanner.nextLine();
                while (newPass.length() < 8)
                {
                    System.out.println("Please re-enter password, must be 8 or more characters!");
                    newPass = scanner.nextLine();
                }
                users.get(userToEdit).setPassword(newPass);
          }

          AdminMenu(scanner);
     }




     public static void printAdminMenu(Scanner scanner)
     {
          System.out.println("Please select 1-5");
          System.out.println("Option 1: Add a User");
          System.out.println("Option 2: Edit a User");
     }
     

}
