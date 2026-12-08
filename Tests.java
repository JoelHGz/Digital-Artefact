public class Tests 
{
    static int passed = 0;
    static int failed = 0;

    static void checks(String name, Object expected, Object actual)
    {
        if (expected.equals(actual))
        {
            System.out.println("PASS: " + name);
            passed++;
        }
        else
        {
            System.out.println("FAIL: " + name + " (expected " + expected + ", got " + actual + ")");
            failed++;
        }
    }

    public static void main(String[] args)
    {
        // Game tests
        Game gameTest = new Game("Zelda", true);
        checks("New game is unrated", false, gameTest.isRated());
        gameTest.setRating(8.5);
        checks("Rating is stored", 8.5, gameTest.getRating());
        checks("Game is rated after setRating", true, gameTest.isRated());
        gameTest.setTitle("Zelda 2");
        checks("Title can be changed", "Zelda 2", gameTest.getTitle());

        Game gameTest2 = new Game("Halo", false);
        checks("Default rating is -1", -1.0, gameTest2.getRating());
        gameTest2.setRating(0);
        checks("Rating 0 counts as rated", true, gameTest2.isRated());
        gameTest2.setRating(10);
        checks("Rating 10 is stored", 10.0, gameTest2.getRating());

        // Account tests
        Account accountTest = new Account("Bob", "pw", true);
        Account accountTest2 = new Account("Joe", "pw2", false);
        checks("Username stored", "Bob", accountTest.getUsername());
        checks("Admin flag stored", true, accountTest.isAdmin());
        checks("Basic user is not admin", false, accountTest2.isAdmin());
        checks("IDs increment", accountTest.getAccountID() + 1, accountTest2.getAccountID());

        Account accountTest3 = new Account("Sam", "oldpass", false);
        accountTest3.setUsername("Samuel");
        checks("setUsername changes username", "Samuel", accountTest3.getUsername());
        accountTest3.setPassword("newpass");
        checks("setPassword changes password", "newpass", accountTest3.getAccountPassword());

        Admin adminTest = new Admin("Kev", "pw", false);
        checks("Admin is always admin", true, adminTest.isAdmin());
        BasicUser basicUserTest = new BasicUser("Jo", "pw", true);
        checks("BasicUser is never admin", false, basicUserTest.isAdmin());
        checks("Admin and BasicUser get different IDs", true, adminTest.getAccountID() != basicUserTest.getAccountID());

        

        System.out.println("\n" + passed + " passed, " + failed + " failed");
    }
}
