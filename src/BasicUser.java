public class BasicUser extends Account
{
    //consrtuctor
    public BasicUser(String username, String accountPassword, boolean isAdmin)
    {
        super(username, accountPassword, false);
    }

}