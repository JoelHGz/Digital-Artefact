public class Game 
{
    private String title;   //all private so only this class can change it if on its own
    private double rating;
    private boolean played;

     //constructor: runs when you write new Game(...) and will set up the starting values

     public Game(String title, boolean played)
     {
        this.title = title; //this method is object being created (initialises)
        this.played = played;
        this.rating = -1;

     }

     //These gets allows other classes to read the private fields

     public String getTitle()
     {
        return title;
     }

     public double getRating()
     {
        return rating;
     }

     public boolean isPlayed()
     {
        return played;
     }

     //These sets allow other classes to change a field

     public void setRating(double rating)
     {
        this.rating = rating; //Makes sure all ratings begin as -1 (not rated)
     }

     public void setTitle(String title)
     {
      this.title = title;
     }

     public boolean isRated()
     {
        return rating >= 0;
     }

     public String toString() //What is shown when game object is printed
     {
        String status;
        if(played)
        {
            status = "Played";
        } else
        {
            status = "Not Played";
        }

        String ratingOutput;
        if (isRated())
        {
            ratingOutput = rating + "/10"; 
        } else
        {
            ratingOutput = "No rating for this game";
        }

        return title + " | " + status + " | " + ratingOutput;
        

     }
}
