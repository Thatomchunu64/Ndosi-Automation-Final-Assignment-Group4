package Commons;

public class Routes {

    public static final String BASE_URL = "https://ndosiautomation.co.za";
    public static final String BASE_PATH = "/APIDEV";

    //Database connection details
    public static final String DB_URL = "jdbc:mysql://102.222.124.22:3306/ndosian6b8b7_teaching";
    public static final String DB_USERNAME = "ndosian6b8b7_teaching";
    public static final String DB_PASSWORD = "^{SF0a=#~[~p)@l1";


    //authorization endpoints
    public static final String LOGIN = BASE_PATH + "/login";
    public static final String REGISTER = BASE_PATH + "/register";

    //ADMIN USERS endpoints
    public static final String UPDATE_USER_ROLE = BASE_PATH + "/admin/users/{id}/role";
    public static final String APPROVE_USER = BASE_PATH + "/admin/users/{id}/approve";


}
