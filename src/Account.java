public class Account
{

    private static int nextAccountID = 1;
    //paramters
    private int accountID;
    private String username;
    private String accountPassword;
    private boolean isAdmin;
    

    //constructor
    public Account(String username, String accountPassword, boolean isAdmin)
    {
        //setters
        setAccountID();
        this.username = username;
        this.accountPassword = accountPassword;
        this.isAdmin = isAdmin;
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

    public boolean isAdmin()
    {
        return isAdmin;
    }

    public void setAccountID()
    {
        this.accountID = nextAccountID;
        nextAccountID++;
    }

    public void setUsername(String username)
    {
        this.username = username;
    }

    public void setPassword(String accountPassword)
    {
        this.accountPassword = accountPassword;
    }

}