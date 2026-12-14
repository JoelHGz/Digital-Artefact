public class Admin extends Account
{
    //consrtuctor
    public Admin(String username, String accountPassword, boolean isAdmin)
    {
        super(username, accountPassword, true);
    }

}