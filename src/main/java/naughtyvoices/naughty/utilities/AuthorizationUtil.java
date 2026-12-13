package naughtyvoices.naughty.utilities;

import jakarta.servlet.http.HttpSession;
import naughtyvoices.naughty.models.UserModel.SessionUser;

public class AuthorizationUtil {

    public enum UserRole {
        STUDENTS,
        TEACHERS,
        ADMIN
    }


    public static SessionUser getLoggedInUser(HttpSession session) {

        if (session == null) {
            return null;
        }

        return (SessionUser) session.getAttribute("user");
    }


    public static boolean hasRole(
            HttpSession session,
            UserRole role) {

        SessionUser user = getLoggedInUser(session);

        return user != null &&
            role.name().equals(user.role());
    }

}


