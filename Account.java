public class Account
{

    private static int nextAccountID = 1;
    //paramters
    private int accountID;
    private String username;
    private String accountPassword;
    

    //constructor
    public Account(String username, String accountPassword)
    {
        //setters
        this.accountID = accountID;
        this.username = username;
        this.accountPassword = accountPassword;
    }

    //getters

    public int getAccountID()
    {
        return accountID;
    }

    public String getUsername()
    {
        return username;
    }

    public String getAccountPassword()
    {
        return accountPassword;
    }

    public void setAccountID()
    {
        this.accountID = nextAccountID;
        nextAccountID++;
    }

}