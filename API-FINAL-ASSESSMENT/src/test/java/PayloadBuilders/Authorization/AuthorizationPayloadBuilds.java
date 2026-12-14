package PayloadBuilders.Authorization;

import org.json.simple.JSONObject;

public class AuthorizationPayloadBuilds {


        public static JSONObject registerUserPayload(String firstName, String lastName, String email, String password, String groupId) {
            JSONObject register = new JSONObject();
            register.put("firstName", firstName);
            register.put("lastName", lastName);
            register.put("email", email);
            register.put("password", password);
            register.put("confirmPassword", password);
            register.put("groupId", groupId);
            return register;
        }

        public static JSONObject loginUserPayload(String email, String password) {
            JSONObject login = new JSONObject();
            login.put("email", email);
            login.put("password", password);
            return login;
        }


}
