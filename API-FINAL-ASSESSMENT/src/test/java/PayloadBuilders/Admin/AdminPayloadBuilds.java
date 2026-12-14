package PayloadBuilders.Admin;

import org.json.simple.JSONObject;

public class AdminPayloadBuilds {

    @SuppressWarnings("unchecked")
    public static JSONObject updateUserRolePayload(String newRole) {
        JSONObject updateRole = new JSONObject();
        updateRole.put("role", newRole);
        return updateRole;
    }

}
