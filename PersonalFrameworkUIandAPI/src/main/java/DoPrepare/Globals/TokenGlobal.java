package DoPrepare.Globals;

public class TokenGlobal {

    public static String TOKEN;
    public static String ID_User;
    public static String EmailAddress;
    public static String VerifyToken;

    public static String getBearerToken()
    {
        return TOKEN;
    }

    public static String getIdUser()
    {
        return ID_User;
    }

    public static String getEmailAddress()
    {
        return EmailAddress;
    }

    public static String getVerifyToken()
    {
        return VerifyToken;
    }

}
