import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Scanner;
import org.junit.jupiter.api.Test;

public class GameTest
{
    @Test
    void newGameStartsUnrated()
    {
        Game game = new Game("Pragmata", false);

        assertFalse(game.isRated());
        assertEquals(-1, game.getRating());
    }

    @Test
    void settingARatingMarksGameAsRated()
    {
        Game game = new Game("Red Dead Redemption II", true);
        game.setRating(9.2);

        assertTrue(game.isRated());
        assertEquals(9.2, game.getRating());
    }

    @Test
    void toStringShowsUnplayedGame()
    {
        Game game = new Game("Pragmata", false);

        assertEquals("Pragmata | Not Played | No rating for this game", game.toString());
    }

    @Test
    void intCheckAsksAgainAfterInvalidInput()
    {
        Scanner fakeInput = new Scanner("abc\n3\n"); //pretends the user typed abc, then 3

        assertEquals(3, GameLogger.intCheck(fakeInput));
    }

    @Test
    void setTitleChangesTheTitle()
    {
        Game game = new Game("Bloodborn", true);
        game.setTitle("Bloodborne");

        assertEquals("Bloodborne", game.getTitle());
    }

    @Test
    void toStringShowsPlayedAndRatedGame()
    {
        Game game = new Game("Bloodbourne", true);
        game.setRating(7.3);

        assertEquals("Bloodbourne | Played | 7.3/10", game.toString());
    }

    @Test
    void ratingOfZeroStillCountsAsRated()
    {
        Game game = new Game("Pragmata", true);
        game.setRating(0);

        assertTrue(game.isRated());
    }

    @Test
    void doubleCheckAsksAgainAfterInvalidInput()
    {
        Scanner fakeInput = new Scanner("great\n8.5\n");

        assertEquals(8.5, GameLogger.doubleCheck(fakeInput));
    }

    @Test
    void basicUserIsNotAdmin()
    {
        BasicUser user = new BasicUser("Joe", "Password", true); //true is ignored

        assertFalse(user.isAdmin());
    }

    @Test
    void adminIsAdmin()
    {
        Admin admin = new Admin("Bob", "Password", false); //false is ignored

        assertTrue(admin.isAdmin());
    }

    @Test
    void eachAccountGetsTheNextId()
    {
        BasicUser first = new BasicUser("Sam", "Password", false);
        BasicUser second = new BasicUser("Alex", "Password", false);

        assertEquals(first.getAccountID() + 1, second.getAccountID());
    }

    @Test
    void setPasswordChangesThePassword()
    {
        BasicUser user = new BasicUser("Joe", "Password", false);
        user.setPassword("NewPassword1");

        assertEquals("NewPassword1", user.getAccountPassword());
    }


public static  class GameBoundaryTest
{

    @Test
    void maximumRatingOfTenIsStored()
    {
        Game game = new Game("Red Dead Redemption II", true);
        game.setRating(10);

        assertTrue(game.isRated());
        assertEquals(10.0, game.getRating());
    }

    @Test
    void ratingJustBelowZeroIsNotRated()
    {
        Game game = new Game("Pragmata", true);
        game.setRating(-0.1);

        assertFalse(game.isRated());
    }

    @Test
    void ratingOfTenIsDisplayedCorrectly()
    {
        Game game = new Game("Bloodbourne", true);
        game.setRating(10);

        assertEquals("Bloodbourne | Played | 10.0/10", game.toString());
    }

    @Test
    void doubleCheckAcceptsWholeNumberTen()
    {
        Scanner fakeInput = new Scanner("10\n");

        assertEquals(10.0, GameLogger.doubleCheck(fakeInput));
    }

    //ERRONEOUS TESTS

    @Test
    void intCheckRejectsDecimalNumber()
    {
        Scanner fakeInput = new Scanner("2.5\n2\n"); //decimal is not a whole number

        assertEquals(2, GameLogger.intCheck(fakeInput));
    }

    @Test
    void intCheckRejectsEmptyInput()
    {
        Scanner fakeInput = new Scanner("\n4\n"); //user just presses enter, then types 4

        assertEquals(4, GameLogger.intCheck(fakeInput));
    }
}
}
